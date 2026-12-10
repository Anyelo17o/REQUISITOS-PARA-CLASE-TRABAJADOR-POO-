# CaliVentas

Aplicación de escritorio en Java Swing para presentar eventos y simular la venta de boletas para conciertos en Cali. Proyecto académico.

## Estado de esta publicación

El repositorio contiene los archivos fuente Java y documentación básica. El JAR compilado, los afiches y las fuentes tipográficas no están incluidos todavía, así que esta publicación aún no puede ejecutarse por sí sola. La compilación requiere esos recursos dentro de `src/recursos`.

## Acceso de demostración

Usuario `Operario`, contraseña `Caliventas`.

## Funciones implementadas en el código fuente

- Acceso del operario y ventana principal con las pestañas Eventos, Comprar y Cerrar sesión.
- Carrusel para tres afiches de eventos con fechas y precios de demostración.
- Formulario con primer nombre, primer apellido, cédula, evento y cantidad de boletas.
- Nombre y apellido admiten letras Unicode, incluidas tildes y ñ. No permiten espacios, números ni signos. La cédula solo admite dígitos ASCII del 0 al 9.
- Límite de tres boletas acumuladas por cédula durante la ejecución. El cupo y el historial se conservan al cerrar sesión, y se reinician al cerrar la aplicación.
- Selección de tarjeta débito o crédito tras validar el formulario, confirmación simulada y resumen de compra.
- Historial en memoria de las compras confirmadas, consultable en Comprar > Ver historial.

## Limitaciones

Es un prototipo académico de escritorio. Las fechas, precios y eventos son datos de demostración y deben confirmarse antes de usarlos en una venta real. El pago es simulado, sin conexión a bancos, pasarelas, inventario ni servicios externos. El acceso usa credenciales de demostración definidas en el código. El historial y el límite por cédula no se guardan al cerrar la aplicación. Swing es una tecnología de escritorio, por lo que GitHub no aloja esta aplicación como página web.

## Compilar cuando estén disponibles los recursos

Se requiere un JDK. Con los archivos de imagen y fuentes tipográficas en `src/recursos`, ejecuta PowerShell desde la carpeta del proyecto:

```powershell
New-Item -ItemType Directory -Force clases | Out-Null
javac -encoding UTF-8 -d clases -sourcepath src src/Main.java
jar cfe CaliVentas.jar Main -C clases . -C src recursos
java -jar CaliVentas.jar
```

Los permisos de uso de las fuentes tipográficas se documentan en los archivos de licencia incluidos en `src/recursos/fuentes`.
