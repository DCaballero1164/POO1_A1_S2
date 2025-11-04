# Proyecto: Representar Direcciones y Clientes

## Descripción

Este proyecto en Java implementa una estructura básica de clases para representar clientes y sus direcciones. Utiliza principios de programación orientada a objetos como encapsulamiento, composición y métodos personalizados (toString). 
Está diseñado como ejercicio práctico para reforzar el uso de clases, paquetes y documentación en Java.

## Estructura de paquetes y clases

- src.app.Main: Clase principal que instancia objetos y ejecuta el programa.
- src.model.Cliente: Representa un cliente con atributos como nombre, correo, teléfono y dirección.
- src.model.Direccion: Representa una dirección con atributos como calle, número, ciudad y región.

## Instrucciones para compilar y ejecutar

### Requisitos

- JDK 17
- IntelliJ IDEA (o cualquier IDE compatible con Java)
- Git (para subir el repositorio)

### Compilación y ejecución desde IntelliJ

1. Abrir el proyecto en IntelliJ IDEA.
2. Asegurarse de que el SDK y JDK 17 esté configurado en File > Project Structure > Project SDK.
3. Marcar la carpeta src como Sources Root si no lo está.
4. Ejecutar la clase Main.java desde el paquete app usando el botón Run o clic derecho → Run 'Main.main()'.

## Notas adicionales

- El proyecto incluye documentación Javadoc en cada clase y método relevante.
- Se recomienda generar el Javadoc con codificación UTF-8 para evitar errores en los caracteres con acentuación:

En caso de tener errore de acentuacion, entrar en la pestaña Tools > Generate javadoc... y agregar la siguiente informacion en Command line arguments: 
-encoding UTF-8 -docencoding UTF-8 -charset UTF-8
