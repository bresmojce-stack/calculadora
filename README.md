# Calculadora de obra

Calculadora para trabajo de topografía y obra en campo, hecha para el celular.
Funciona en Android y iPhone, se adapta a cualquier pantalla y **trabaja sin internet**.

**Dirección de la app:** https://bresmojce-stack.github.io/calculadora/

Versión actual: **61**

---

## Índice

1. [Qué tiene la app](#qué-tiene-la-app)
2. [Cómo se usa la calculadora](#cómo-se-usa-la-calculadora)
3. [Módulos](#módulos)
4. [Instalar en el celular](#instalar-en-el-celular)
5. [Historial de cambios](#historial-de-cambios)
6. [Cómo se hizo (proceso)](#cómo-se-hizo-proceso)
7. [Archivos](#archivos)
8. [Publicar una versión nueva](#publicar-una-versión-nueva)
9. [Pendiente](#pendiente)

---

## Qué tiene la app

- **Calculadora** con operaciones anteriores en pantalla, memorias A y B, FIX de decimales, π, √, x², xʸ y %.
- **Concreto**: cámaras, sardineles, losas y muros, con materiales.
- **Coordenadas**: distancia y azimut, desplazar, área, replanteo y abscisado.
- **Niveles**: paso de cambio, vías (rasante, estructura, cotas del eje), terrazas y tubería.
- **Geometría**: curva (radio, ángulo, longitud, cuerda, flecha, tangente), cuadrado, rectángulo, círculo, triángulos y trapecio, con sus fórmulas.
- **Conversiones**: longitud, área, volumen, masa, velocidad, caudal, presión, fuerza, ángulos, pendiente y temperatura.
- **Modo sol** (claro, para pleno sol) y **modo sombra** (oscuro).
- **Teclado propio**: solo punto decimal, nunca coma. El teclado nunca tapa la casilla en la que se escribe.
- **Botón Limpiar** (escoba) en cada módulo: se toca dos veces («¿Borrar todo?») para borrar los datos.
- **Todo empieza en blanco.** Al cerrar la app no se guardan datos ni operaciones. Solo se recuerdan el modo sol/sombra y el FIX.
- **Buscador** en la pantalla principal para llegar rápido a cualquier cálculo o conversión.

---

## Cómo se usa la calculadora

### Operaciones anteriores (cinta)
Cada vez que toca **=**, la operación queda escrita arriba con su resultado y la línea de abajo queda lista para una nueva.
Así se ven las operaciones anteriores sin que se borren, como en una calculadora de cinta.

- Si empieza con un signo (+ − × ÷) justo después de =, sigue con el último resultado.
- Con muchas operaciones, la pantalla se desliza con el dedo.
- **AC** borra la línea de abajo. Con la línea vacía, **AC** otra vez borra toda la cinta.

### Corregir una operación anterior
- **Toque cualquier operación de arriba**: se abre en su misma fila (verde claro con borde punteado) con el cursor adentro.
- Corrija con el teclado y con ◀ ▶ para mover el cursor. El resultado se va viendo mientras escribe.
- **=** guarda la corrección en el mismo lugar.
- **AC** cancela y la operación queda como estaba.
- Lo que estaba escribiendo abajo no se pierde: vuelve al terminar.
- **⌫ o ◀ ▶ justo después de =** abre la última operación para corregirla.
- Las operaciones que usaron ese resultado no se recalculan solas.

### Memorias y decimales
- **Guardar** pone el resultado en la memoria **A** o **B**, para usarlo luego en otra operación.
- **FIX** cambia cuántos decimales se muestran (por ejemplo 3 decimales para cotas).

---

## Módulos

### Concreto
Volumen de concreto y materiales para cámaras, sardineles, losas y muros.

### Coordenadas
Distancia y azimut entre puntos, desplazar un punto, área por coordenadas, replanteo y abscisado.
Los ángulos se escriben en grados, minutos y segundos con la tecla ° ′ ″.

### Niveles
- **Paso de cambio** (nivelación).
- **Vías**:
  - **Rasante**: con la cota inicial, la cota final, la pendiente y la distancia; se dejan tres datos y el que falta se calcula solo.
  - **Estructura**: capas de la vía.
  - **Cotas del eje**.
- **Terrazas**: cota 0, capas, cota de roca o excavación, y m².
- **Tubería** (un tramo de cámara a cámara):
  - Datos: nombre del tramo, Ø en pulgadas (solo informativo), batea inicial y final y distancia **de eje a eje** como vienen en el plano, pendiente del plano, colchón de grava (0.15), grueso del tubo (opcional) y la medida de batea a espigo tomada en obra.
  - Cámara inicial y final: Ø 1.2 (pared a 0.60 del eje), Ø 1.5 (0.75) o cabezal (0). La medida se puede corregir.
  - **Con 3 de 4 datos sale el cuarto** (como en Vías): batea inicial, batea final, distancia y pendiente (+ sube, − baja, como en Vías). El dato vacío se calcula y queda marcado «calculado». Para calcular otro, se borra con C.
  - **Comprobación**: con los 4 datos, la app revisa si cuadran (✓; si no, la diferencia y qué batea final daría esa pendiente). También la longitud libre entre paredes.
  - **Tabla cada 3 o 5 m** desde el eje: batea, grava (arriba del colchón) y excavación (grava − colchón). Marca las paredes de las cámaras.
  - **Tubo a tubo** desde la pared de la cámara inicial: cada medida se suma a la anterior y da la batea y la cota del espigo (batea + batea a espigo). Al llenar el último tubo aparece otro. Abajo dice cuánto falta para la pared de la cámara final.

### Geometría
Se elige la figura, se ve el dibujo y las fórmulas, y con los datos que se tengan sale el resto (marcado «calculado»).
Si hay más datos de los necesarios, la app usa los últimos que se escribieron y avisa si los otros no cuadran.

| Figura | Datos | Con cuántos sale el resto |
|---|---|---|
| Curva | radio, ángulo (viene en 90°, botones 90/60/45), longitud, cuerda, flecha, tangente; ancho opcional | 2 |
| Cuadrado | lado, área, perímetro, diagonal | 1 |
| Rectángulo | largo, ancho, área, perímetro, diagonal | 2 |
| Círculo | radio, diámetro, perímetro, área | 1 |
| Triángulo rectángulo | catetos, hipotenusa, ángulos α y β, área | 2 |
| Triángulo | tres lados y tres ángulos (da el área) | 3 |
| Trapecio | base mayor, base menor, altura, área | 3 |

- **Curva**: con el radio y 90° da la longitud (1/4 del círculo), la cuerda, la flecha y la tangente (a 90° es igual al radio). Con cuerda y flecha medidas en obra saca el radio. Con el ancho del sardinel o andén da la longitud por el borde de R + ancho y de R − ancho.
- **Triángulo**: si con dos lados y un ángulo puede haber dos triángulos, avisa y muestra el de ángulos más cerrados.

### Conversiones
Se escribe en cualquiera de las dos casillas y la otra se calcula. El botón ⇅ cambia las unidades de lado.
Muestra la fórmula («Multiplicar por» / «Dividir entre») y una tabla con todas las equivalencias.

| Categoría | Unidades destacadas |
|---|---|
| Longitud | m, cm, mm, km, pulgada, pie, yarda, vara (0.8 m) |
| Área | m², cm², ha, km², vara², fanegada (6400 m²), plaza, cuadra, acre |
| Volumen | m³, litro, galón (3.785 L), pie³, yarda³ |
| Masa | kg, t, libra colombiana (0.5 kg), arroba (12.5 kg), carga (125 kg) |
| Velocidad | m/s, km/h, mi/h, nudo |
| Caudal | L/s, m³/h, galón/min |
| Presión | psi, MPa, kgf/cm², bar, kPa |
| Fuerza | N, kN, kgf, tf, lbf |
| Ángulos | grados decimales, ° ′ ″, gon, milésimas, radianes |
| Pendiente | %, grados, talud (H:1) |
| Temperatura | °C, °F, K |

Los valores se revisaron con fuentes oficiales (pulgada = 0.0254 m, libra fuerza = 4.4482216 N, etc.).
Ejemplos comprobados: 3000 psi = 20.684 MPa = 210.92 kgf/cm² · 1 fanegada = 0.64 ha · talud 1.5:1 = 66.67 %.

---

## Instalar en el celular

Abra la dirección de la app con internet, una sola vez.
En la pantalla principal aparece el botón **Instalar la app en este celular** cuando el celular lo permite.

**Android (Chrome)**
1. Abra el enlace en Chrome.
2. Toque **Instalar la app en este celular**, o el menú ⋮ → **Instalar aplicación**.
3. Queda el ícono en el celular y abre como una app normal, sin barra del navegador.

**Xiaomi, Redmi o Poco (MIUI / HyperOS)**
Estos celulares bloquean por defecto que Chrome ponga íconos en la pantalla de inicio:
1. Ajustes → Aplicaciones → Administrar aplicaciones → **Chrome** → **Otros permisos**.
2. Active **Accesos directos de la pantalla de inicio** (o «Crear accesos directos»).
3. Use **Chrome** (no Mi Browser), abra el enlace y toque **Instalar la app en este celular**.

**iPhone (Safari)**
1. Abra el enlace en **Safari** (en iPhone solo Safari permite instalar).
2. Toque el botón **Compartir** (cuadro con flecha hacia arriba).
3. Toque **Agregar a pantalla de inicio** → **Agregar**.

Después de instalarla, ya funciona sin señal.

**APK para Android (para pasar por WhatsApp)**
Para celulares que no dejan instalar desde el navegador hay un APK con la app adentro (funciona sin internet desde el primer momento):
- Enlace fijo: https://github.com/bresmojce-stack/calculadora/releases/latest/download/calculadora-de-obra.apk
- Al abrirlo, Android pide permiso para «instalar apps desconocidas» (de WhatsApp, Chrome o Archivos): se da una vez.
- **Se actualiza sola**: el APK carga la app desde GitHub Pages y la guarda en el celular, igual que la versión instalada desde el navegador. Con internet trae los cambios; sin internet usa la última guardada, y si la primera vez no hay señal usa la copia que trae el APK.
- Solo hay que instalar un APK nuevo cuando cambia la parte de Android (ícono, nombre, botón atrás). Para eso se sube el número `capa` en `apk.json`: la app avisa «Descargar el APK nuevo» y se instala encima, sin desinstalar.
- GitHub arma el APK solo cada vez que cambia la app (archivo `.github/workflows/apk.yml`).
- El APK va firmado con una llave que GitHub guarda cifrada en el lanzamiento «firma», con la clave del secreto `APK_PASS` (Settings → Secrets and variables → Actions). **No borre ese lanzamiento ni pierda la clave**: sin ellos los celulares no aceptan las actualizaciones y habría que desinstalar e instalar de nuevo.
- En iPhone no existen los APK: se instala desde Safari.

**Para recibir una versión nueva:** abra la app con internet, ciérrela y vuelva a abrirla.
El número de versión aparece abajo en la pantalla principal.

---

## Historial de cambios

### Versión 61: APK de Android que se actualiza solo
- APK con la app adentro para pasar por WhatsApp; se actualiza desde GitHub sin reinstalar.

### Versión 60: módulo de Geometría
- Curva, cuadrado, rectángulo, círculo, triángulo rectángulo, triángulo y trapecio: con los datos que se tengan sale el resto, con dibujo y fórmulas.

### Versión 59: ícono propio
- Ícono nuevo: calculadora con casco de obra y retroexcavadora, en negro y amarillo.

### Versión 58: pendiente con signo en Tubería
- La pendiente funciona como en el resto de la app: positiva sube (suma), negativa baja (resta).

### Versión 57: Tubería calcula el dato que falta
- Igual que en Vías: con 3 de los 4 datos (batea inicial, batea final, distancia y pendiente) sale el cuarto.

### Versión 56: módulo de Tubería
- Tramo de cámara a cámara con bateas de eje a eje, comprobación de la pendiente del plano, tabla de batea, grava y excavación cada 3 o 5 m, y tubo a tubo con la cota del espigo.

### Versión 55: corregir operaciones anteriores
- Al tocar una operación de la cinta se abre en su fila para corregirla.
- Antes, tocarla ponía su resultado abajo, lo que era poco práctico.

### Versión 54: operaciones anteriores en pantalla
- Al dar = la operación queda arriba y se puede hacer otra sin borrar la anterior (como la calculadora de cinta).

### Versión 53: arreglo de instalación en Xiaomi/Poco
- No se instalaba en un Poco X8 Pro Max (en un Motorola Edge 60 Fusion sí).
- Se agregó el botón **Instalar la app en este celular** y los pasos para dar el permiso de accesos directos a Chrome.
- En iPhone el botón explica cómo instalar desde Safari.

### Versión 52: módulo de Conversiones
- 11 categorías con unidades reales, incluidas las colombianas (vara, fanegada, plaza, cuadra, libra, arroba, carga).
- Fórmula visible, tabla de equivalencias y búsqueda desde la pantalla principal.

### Versión 51: pantalla de operaciones más grande
- Había mucho espacio entre los botones de arriba y los números.
- La pantalla de operaciones ahora ocupa ese espacio y los números son más grandes.

### Versión 50: app instalable y sin internet (publicada en GitHub)
- Se publicó en GitHub Pages.
- Se puede instalar como app en Android y iPhone.
- Funciona sin internet después de abrirla una vez; las letras e íconos quedan guardados en el celular.
- Se adapta a pantallas de todos los tamaños, incluidas las de borde curvo y con muesca.

### Antes de GitHub (versiones 1 a 49)
Se construyó paso a paso según las pruebas en campo:
- Calculadora principal con teclado propio (solo punto), memorias A y B, historial y FIX.
- Módulos de **Concreto**, **Coordenadas** y **Niveles**.
- Niveles: paso de cambio; vías con rasante, estructura y **cotas del eje** (se dejó claro que son del eje); terrazas con cota 0, capas, cota de roca/excavación y m².
- Cotas por capa en columnas centradas.
- Se quitó el cuadro verde de resultados repetidos para no duplicar datos.
- Rasante: la casilla vacía se calcula sola y la cota inicial va de primera; ya no se bloquea la cota final.
- El teclado ya no tapa la casilla en la que se escribe.
- Mejor contraste de colores en el modo sombra.
- Botón **Limpiar** con escoba en todos los módulos; se quitó el botón de inicio porque hacía lo mismo que volver.
- Todo empieza en blanco y no se guardan datos al cerrar.
- Ningún cálculo falla ni muestra avisos cuando las casillas están vacías.

---

## Cómo se hizo (proceso)

1. **Por partes.** Cada cambio salió de lo que se veía al usarla en el celular: se pedía, se hacía, se probaba y se publicaba.
2. **Una sola página.** Toda la app está en `index.html` (HTML, estilos y JavaScript sin librerías externas), así carga rápido y funciona sin señal.
3. **Pruebas antes de publicar.** Cada versión se probó con un navegador automático (Chromium con Playwright):
   - Tamaños de pantalla: iPhone SE, iPhone 14, iPhone 15 Pro Max, Galaxy S8, Galaxy A55, Pixel 7, Moto G4 e iPad Mini. Ninguna pantalla se desborda y la tecla = siempre se ve.
   - Que el teclado no tape ninguna casilla de los módulos (222 revisadas en tres tamaños de pantalla, incluida Geometría).
   - Que funcione sin internet (se corta la red y se recarga).
   - Que la app sea instalable (sin errores de instalación de Chrome).
   - Que Limpiar deje todo en blanco y no queden datos guardados.
   - Cálculos con resultados conocidos (por ejemplo 28 conversiones revisadas).
4. **Publicación.** Cada versión se guarda en GitHub (rama `claude/app-instalable`) y GitHub Pages la publica sola en un par de minutos.
5. **Actualización en el celular.** El archivo `sw.js` guarda la app en el celular. Cuando cambia su número de versión, el celular baja la nueva al abrirla con internet.

---

## Archivos

| Archivo | Para qué sirve |
|---|---|
| `index.html` | Toda la app |
| `manifest.webmanifest` | Nombre, ícono y colores para instalarla |
| `sw.js` | Guarda la app en el celular para usarla sin internet |
| `fonts/` | Letras de la app (Inter y Chivo Mono), guardadas para que se vean igual sin internet |
| `icons/` | Ícono de la app (calculadora con casco y retroexcavadora) en los tamaños para Android, iPhone y el navegador |
| `android/` | Proyecto del APK de Android: la app dentro de una ventana web, con el botón atrás y el color de las barras |
| `apk.json` | Versión de la parte Android: si se sube, la app avisa que hay un APK nuevo |
| `.github/workflows/apk.yml` | Arma y publica el APK en GitHub |
| `.nojekyll` | Hace que GitHub Pages publique los archivos tal cual |

---

## Publicar una versión nueva

1. Cambie `index.html`.
2. Suba el número de versión que se ve abajo en la pantalla principal (dentro de `index.html`).
3. Suba también el número `VERSION` en `sw.js` (por ejemplo de `v55` a `v56`).
4. Guarde los cambios en GitHub. GitHub Pages publica la versión nueva en unos minutos.
5. Anote el cambio en el [historial](#historial-de-cambios) de este archivo.

---

## Pendiente

- Queda un espacio **Libre** en la pantalla principal.
- Ideas para más adelante: guardar varios tramos de tubería seguidos, o más tipos de cámara.
