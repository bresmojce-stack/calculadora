/* Guarda la app en el celular para que funcione sin internet.
   Al publicar cambios, sube el número de VERSION: así el celular descarga la versión nueva. */
const VERSION = 'v61';
const CACHE = 'calculadora-' + VERSION;
const FILES = [
  './',
  './index.html',
  './manifest.webmanifest',
  './fonts/inter.woff2',
  './fonts/chivo-mono.woff2',
  './icons/icon-192.png',
  './icons/icon-512.png',
  './icons/icon-maskable-512.png',
  './icons/apple-touch-icon.png',
  './icons/favicon-64.png'
];

self.addEventListener('install', (e) => {
  e.waitUntil(caches.open(CACHE).then((c) => c.addAll(FILES)).then(() => self.skipWaiting()));
});

self.addEventListener('activate', (e) => {
  e.waitUntil(
    caches.keys()
      .then((keys) => Promise.all(keys.filter((k) => k.startsWith('calculadora-') && k !== CACHE).map((k) => caches.delete(k))))
      .then(() => self.clients.claim())
  );
});

/* Primero lo guardado (abre al instante, con o sin señal); si hay internet, se actualiza por detrás. */
self.addEventListener('fetch', (e) => {
  const req = e.request;
  if (req.method !== 'GET' || new URL(req.url).origin !== location.origin) return;
  /* el aviso de APK nuevo siempre se pregunta a internet */
  if (req.url.endsWith('apk.json')) return;
  const key = req.mode === 'navigate' ? './index.html' : req;
  e.respondWith(
    caches.open(CACHE).then((c) =>
      c.match(key, { ignoreSearch: true }).then((hit) => {
        const net = fetch(req).then((res) => {
          if (res && res.ok) c.put(key, res.clone());
          return res;
        }).catch(() => hit);
        return hit || net;
      })
    )
  );
});
