package co.calculadora.obra;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.webkit.WebViewAssetLoader;

/* La app se carga desde GitHub Pages y se guarda en el celular (service worker): así se actualiza sola.
   Si la primera vez no hay internet, usa la copia que viene dentro del APK. */
public class MainActivity extends Activity {
    private static final String WEB = "https://bresmojce-stack.github.io/calculadora/";
    private static final String COPIA = "https://appassets.androidplatform.net/assets/index.html";
    private WebView web;
    private boolean enCopia = false;

    @Override
    protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        web = new WebView(this);
        setContentView(web);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setTextZoom(100);
        s.setAllowFileAccess(false);

        final WebViewAssetLoader cargador = new WebViewAssetLoader.Builder()
                .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
                .build();
        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) {
                return cargador.shouldInterceptRequest(r.getUrl());
            }

            /* sin internet y sin copia guardada: se abre la que trae el APK */
            @Override
            public void onReceivedError(WebView v, WebResourceRequest r, WebResourceError e) {
                if (r.isForMainFrame() && !enCopia) { enCopia = true; v.loadUrl(COPIA); }
            }

            /* los enlaces de afuera (por ejemplo, descargar el APK nuevo) se abren en el navegador */
            @Override
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                Uri u = r.getUrl();
                if ("appassets.androidplatform.net".equals(u.getHost())) return false;
                if (u.toString().startsWith(WEB) && !u.getPath().endsWith(".apk")) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, u)); } catch (Exception e) { }
                return true;
            }
        });
        web.addJavascriptInterface(new Barra(), "AndroidBar");
        web.addJavascriptInterface(new App(), "AndroidApp");

        if (estado != null) web.restoreState(estado);
        else web.loadUrl(WEB);
    }

    /* la página pregunta qué versión de la parte Android tiene este APK (apk.json → "capa") */
    private static class App {
        @JavascriptInterface
        public int capa() { return BuildConfig.CAPA; }
    }

    /* el modo sol / sombra de la app pinta también las barras del celular */
    private class Barra {
        @JavascriptInterface
        public void set(final String color, final boolean claro) {
            runOnUiThread(() -> {
                try {
                    Window w = getWindow();
                    int c = Color.parseColor(color);
                    w.setStatusBarColor(c);
                    w.setNavigationBarColor(c);
                    View d = w.getDecorView();
                    int f = d.getSystemUiVisibility();
                    f = claro ? (f | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR) : (f & ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                    if (Build.VERSION.SDK_INT >= 26) f = claro ? (f | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR) : (f & ~View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
                    d.setSystemUiVisibility(f);
                } catch (Exception e) { }
            });
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        super.onSaveInstanceState(estado);
        web.saveState(estado);
    }

    /* atrás: cierra el teclado o vuelve a la calculadora; en la calculadora sale de la app */
    @Override
    public void onBackPressed() {
        web.evaluateJavascript("window.appBack ? appBack() : false", (v) -> {
            if (!"true".equals(v)) MainActivity.super.onBackPressed();
        });
    }
}
