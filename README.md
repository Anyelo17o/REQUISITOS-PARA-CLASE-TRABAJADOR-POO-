# CaliVentas

Aplicación de escritorio en Java Swing para presentar eventos y simular la venta de boletas para conciertos en Cali. Proyecto académico.

## Descargar y ejecutar

Descarga [CaliVentas.jar](CaliVentas.jar). Requiere Java 8 o posterior. Ejecuta con doble clic o con `java -jar CaliVentas.jar`.

Usuario `Operario`, contraseña `Caliventas`.

## Funciones implementadas

- Acceso de operario y ventana principal con las pestañas Eventos, Comprar y Cerrar sesión.
- Carrusel de tres afiches, eventos con fechas y precios de demostración.
- Compra con primer nombre, primer apellido, cédula, evento y cantidad.
- Nombre y apellido admiten solo letras, incluidas tildes y ñ. Cédula admite solo dígitos del 0 al 9.
- Máximo acumulado de tres boletas por cédula durante la ejecución. El cupo y el historial sobreviven al cierre de sesión, se reinician al cerrar CaliVentas.
- Pago simulado con selección de débito o crédito y resumen de compra.
- Historial de compras confirmadas en memoria, consultable desde Comprar > Ver historial.

## Limitaciones

Es un prototipo académico de escritorio. Fechas, precios e imágenes son datos de demostración. No hay conexión con bancos, pasarela de pago, inventario ni servicios externos. La autenticación usa credenciales de demostración incluidas en el código. El historial y el límite por cédula solo se conservan durante la ejecución del programa. El proyecto Swing no es un sitio web.

## Compilar

Requiere un JDK. Desde esta carpeta ejecuta en PowerShell:

```powershell
New-Item -ItemType Directory -Force clases | Out-Null
javac -encoding UTF-8 -d clases -sourcepath src src/Main.java
jar cfe CaliVentas.jar Main -C clases . -C src recursos
java -jar CaliVentas.jar
```

Las fuentes Java están en `src`, los afiches y fuentes tipográficas en `src/recursos`. Las licencias de las fuentes están junto a cada archivo.
