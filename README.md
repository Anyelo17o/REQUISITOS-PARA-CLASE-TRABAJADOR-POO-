# CaliVentas

Aplicación de escritorio en Java Swing para presentar eventos y simular la venta de boletas para conciertos en Cali. Proyecto académico.

## Descargar y ejecutar

La versión compilada está disponible en [CaliVentas.jar](CaliVentas.jar) dentro del repositorio. Se requiere Java 8 o posterior. Descarga el archivo y ejecútalo con doble clic o desde una terminal:

```powershell
java -jar CaliVentas.jar
```

El acceso de demostración es:

| Campo | Valor |
| --- | --- |
| Usuario | `Operario` |
| Contraseña | `Caliventas` |

## Funciones implementadas

- Pantalla de acceso que abre la ventana principal al autenticar al operario.
- Pestaña Eventos con carrusel de tres afiches y navegación anterior/siguiente.
- Eventos de demostración con imágenes, fechas y precios en pesos colombianos.
- Formulario de compra con primer nombre, primer apellido, cédula, evento y cantidad.
- Validación de nombres con letras Unicode, incluidas tildes y ñ. No permite espacios, números ni signos.
- Validación de cédula con dígitos ASCII del 0 al 9.
- La cédula debe tener entre 5 y 10 dígitos. El rango permite números históricos más cortos y limita los números actuales de NUIP a 10 dígitos.
- Interfaz con colores cálidos, morado, turquesa y coral para diferenciar navegación, acciones y datos.
- Límite acumulado de tres boletas por cédula durante la ejecución de la aplicación. Se conserva al cerrar sesión y volver a entrar. Al cerrar el programa, los datos en memoria se reinician.
- Selección excluyente de tarjeta débito o crédito, habilitada después de registrar datos válidos.
- Confirmación simulada y resumen de cliente, evento, cantidad, total y medio de pago.
- Historial en memoria de las compras confirmadas, consultable desde Comprar > Ver historial.
- Cierre de sesión que vuelve al ingreso sin cerrar la aplicación.

## Estado y limitaciones

Este proyecto es un prototipo académico de escritorio. Las fechas, precios y afiches se han definido para la demostración y deben confirmarse antes de usarlos como información de eventos reales.

El formulario simula la compra. No se conecta a un banco, pasarela de pago, inventario ni sistema externo. Los registros de venta y el historial viven en memoria y se eliminan al cerrar la aplicación. El inicio de sesión usa credenciales de demostración definidas en el código. Por ello, el acceso no constituye autenticación segura para producción.

La interfaz está hecha con Swing y funciona como programa de escritorio. GitHub publica el código y permite descargar el JAR, pero no convierte la aplicación en una página web.

## Compilar desde el código fuente

Se requiere un JDK. Desde la carpeta `CaliVentas`, ejecuta en PowerShell:

```powershell
New-Item -ItemType Directory -Force clases | Out-Null
javac -encoding UTF-8 -d clases -sourcepath src src/Main.java
jar cfe CaliVentas.jar Main -C clases . -C src recursos
java -jar CaliVentas.jar
```

Las fuentes y sus licencias están en `src/recursos/fuentes`. Las vistas están en `src/vista`, la lógica de interacción en `src/controlador`, y las clases de eventos y ventas en `src/modelo`.

## Estructura

```text
CaliVentas/
├── CaliVentas.jar
├── README.md
├── LEEME.txt
└── src/
    ├── Main.java
    ├── controlador/
    ├── modelo/
    ├── recursos/
    └── vista/
```

## Publicación

El repositorio contiene el código fuente, los recursos gráficos y el JAR compilado para descargar. Para compartir el código, usa la URL del repositorio. Para ejecutar la aplicación, descarga `CaliVentas.jar` desde la página del repositorio.
