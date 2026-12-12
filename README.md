# Calculadora de obra

Calculadora para trabajo de topografía y obra en campo, hecha para el celular.

- **Calculadora** con memorias A y B, historial, FIX de decimales, π, √, x², xʸ y %.
- **Concreto**: cámaras, sardineles, losas y muros, con materiales.
- **Coordenadas**: distancia y azimut, desplazar, área, replanteo y abscisado.
- **Niveles**: paso de cambio, vías (rasante, estructura, cotas del eje) y terrazas.
- **Conversiones**: longitud, área (incluye vara, fanegada, plaza, cuadra), volumen, masa (libra colombiana, arroba, carga), velocidad, caudal, presión (psi, MPa, kgf/cm²), fuerza, ángulos (° ′ ″, gon, milésimas), pendiente y temperatura.
- **Modo sol** (claro, para pleno sol) y **modo sombra** (oscuro).
- Teclado propio: solo punto decimal, nunca coma.
- **Funciona sin internet** después de abrirla una vez.
- Se adapta a cualquier celular, Android o iPhone. Al cerrar, los datos quedan en blanco.

## Instalar en el celular

Abra la dirección de la app (GitHub Pages) con internet, una sola vez:

**Android (Chrome)**
1. Abra el enlace en Chrome.
2. Toque el menú ⋮ → **Instalar aplicación** (o **Agregar a la pantalla principal**).
3. Queda el ícono en el celular y abre como una app normal, sin barra del navegador.

**Xiaomi, Redmi o Poco (MIUI / HyperOS)**
Estos celulares bloquean por defecto que Chrome ponga íconos en la pantalla de inicio:
1. Ajustes → Aplicaciones → Administrar aplicaciones → **Chrome** → **Otros permisos**.
2. Active **Accesos directos de la pantalla de inicio** (o «Crear accesos directos»).
3. Use **Chrome** (no Mi Browser), abra el enlace y toque **Instalar la app en este celular** o el menú ⋮ → **Instalar aplicación**.

**iPhone (Safari)**
1. Abra el enlace en **Safari** (en iPhone solo Safari permite instalar).
2. Toque el botón **Compartir** (cuadro con flecha hacia arriba).
3. Toque **Agregar a pantalla de inicio** → **Agregar**.

Después de instalarla, ya funciona sin señal.

## Archivos

| Archivo | Para qué sirve |
|---|---|
| `index.html` | Toda la app |
| `manifest.webmanifest` | Nombre, ícono y colores para instalarla |
| `sw.js` | Guarda la app en el celular para usarla sin internet |
| `fonts/` | Letras de la app, guardadas para que se vean igual sin internet |
| `icons/` | Íconos para Android, iPhone y el navegador |

## Publicar una versión nueva

Al cambiar `index.html`, suba también el número `VERSION` en `sw.js` (por ejemplo de `v50` a `v51`).
Así los celulares descargan la versión nueva la próxima vez que abran la app con internet.
