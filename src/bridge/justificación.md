# Justificación ejercicio 2 — Bridge

## Problema

Si usas herencia tradicional, tendrías que crear clases como: NotificacionMensajeWeb, NotificacionAlertaWeb, NotificacionMensajeMovil, NotificacionAlertaMovil, etc. Esto lleva rápidamente a una explosión combinatoria de subclases difíciles de mantener.

En este ejercicio tenemos dos "componentes": el tipo de notificación y la propia plataforma. Si utilizamos herencia terminaríamos con clases anidadas y eso no es lo ideal en este caso. Utilizando el patrón bridge podemos separar estos componentes en dos jerarquías independientes y que se puedan combinar de diferentes maneras sin necesidad de modificar el código de los componentes. Como tenemos una abstracción (los tipos de notificaciones) y una implementación (en qué plataforma vamos a mostrar la notificación) por medio de la composición podemos reemplazar la herencia, con esto logramos que si el día de mañana agregamos una nueva plataforma o tipo de notificación solo debemos crear una nueva implementación o abstracción sin necesidad de modificar el código existente.

Para este ejercicio descartamos el patrón adapter ya que este nos da la posibilidad de conectar interfaces incompatibles que ya deberían existir pero en este caso estamos "construyendo" el sistema desde cero, no estamos adaptando algo existente.

## Solución propuesta

Se aplicó el patrón **Bridge** con dos jerarquías separadas:

- **Abstracción** (`Notification`): clase abstracta que mantiene una referencia `protected Platform platform` y define el método `abstract void draw()`. Cada subclase concreta (`Message`, `Alert`, `Confirmation`, `Warning`) implementa `draw()` delegando el renderizado a la plataforma.
- **Implementación** (`Platform`): interfaz con el método `renderNotification(String notificationType, int x, int y, int width, int height)`. Las implementaciones concretas (`Desktop`, `Mobile`, `Web`) proveen el renderizado específico de cada plataforma.

La comunicación entre jerarquías ocurre por **composición**: `Notification` tiene un campo `Platform`, no hereda de ella.

## Beneficios y cómo se reflejan en el código

### Separación de responsabilidades
Separar la lógica de la notificación del medio por el que se presenta. `Notification` solo define qué mostrar, `Platform` solo define cómo renderizarlo. Cada clase tiene una única responsabilidad.

### Escalabilidad
Poder agregar nuevas plataformas o tipos de notificación sin modificar el resto del sistema. Crear `LinuxDesktop implements Platform` o `Error extends Notification` no requiere cambios en nada existente.

### Reducción de clases
Evitar la multiplicación de clases para cada combinación. Sin Bridge: 4 notificaciones × 3 plataformas = 12 clases. Con Bridge: 4 + 3 = 7 clases, más sencillas y sin duplicación.

### Flexibilidad en tiempo de ejecución
Poder cambiar la plataforma dinámicamente si es necesario. Como la plataforma se recibe por constructor (composición), se puede pasar cualquier implementación sin modificar la notificación.