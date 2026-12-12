# Módulo Tubería — diseño (aprobado)

## Intención
Calcular en campo, tramo por tramo (cámara a cámara), las cotas que se chequean al instalar tubería:
batea, grava, excavación y espigo, y comprobar que la pendiente del plano coincide con las bateas.

## Entradas
- Nombre del tramo (texto, opcional).
- Ø en pulgadas (solo informativo).
- Cámara inicial / final: 1.2 | 1.5 | cabezal → distancia eje–pared 0.60 | 0.75 | 0 (editable).
- Batea inicial, batea final (en eje de cámara), distancia eje a eje.
- Pendiente del plano (%), solo para comparar.
- Colchón de grava (0.15 por defecto), grueso del tubo (opcional, vacío = 0).
- Batea a espigo (medido en obra).
- Intervalo de chequeo: 3 o 5 m.
- Medidas de cada tubo (lista).

## Resultados
- Pendiente real = (bi − bf) / D × 100; ✓ si |dif| < 0.005 %, si no, diferencia.
- Longitud libre = D − pared inicial − pared final.
- Tabla cada 3/5 m desde el eje: abscisa, batea, grava = batea − grueso, excavación = grava − colchón. Incluye la abscisa final D.
- Tubo a tubo desde la pared: acumulado, abscisa = pared ini + acum., batea, espigo = batea + batea-espigo. Falta para la pared final = libre − acumulado.

## Restricciones
Mismo teclado (solo punto), no tapa la casilla, botón escoba, empieza en blanco, sin avisos con casillas vacías, usa FIX, offline.

## Enfoques
Uno solo razonable: pestaña «Tubería» dentro de Niveles (ya existe el lugar), con el mismo patrón de tarjetas y tablas que Vías/Terrazas.
Un módulo aparte duplicaría la navegación sin ganar nada.

## Decisiones del constructor
Distribución visual, nombres de casillas, cómo se agregan/borran tubos.
