# Justificación ejercicio 1 — Builder

## Problema

Crear un objeto `Car` con múltiples configuraciones (motor, color, llantas, equipo de sonido, interiores, sunroof, GPS) llevaría a un **constructor telescópico** de 7 parámetros. Cada combinación de atributos opcionales requeriría un constructor sobrecargado distinto, resultando en código difícil de mantener, leer y extender.

En el primer ejercicio se nos presenta el problema de poderle brindar al usuario personalizar y ordenar un automóvil, ya que no queremos crear múltiples clases para cada tipo de automóvil. En este problema solo contamos con una sola clase que en sí representa la estructura general de un automóvil el cual puede ser configurado de múltiples maneras.

Con el patrón builder podemos construir objetos complejos paso a paso, utilizando un director para definir el orden en que se deben construir los diferentes componentes del automóvil y luego obtener el objeto resultante. Este patrón también nos da la flexibilidad de cambiar el orden de construcción de los componentes sin necesidad de modificar la clase del automóvil y gracias a la clase "Director" podemos definir recetas sin que el cliente sepa los detalles internos del automóvil.

En un principio pensamos que podíamos usar el patrón factory o abstract factory pero el problema con estos patrones es que estos nos ayudan a crear grupos o familias de objetos relacionados pero en este caso solo tenemos una clase, la clase Automóvil.

## Solución propuesta

Se aplicó el patrón **Builder** con cuatro participantes:

- **`Builder`** (interfaz): define los pasos de construcción con métodos `set*()` que retornan `Builder`, permitiendo **method chaining**.
- **`CarBuilder`** (builder concreto): implementa la interfaz, acumula valores con defaults `""` y produce el objeto `Car` mediante `getCar()`.
- **`Car`** (producto): clase inmutable con todos sus campos `final`. Se construye una sola vez en `getCar()` a partir de los valores acumulados.
- **`Director`**: define recetas de construcción (`constructSimpleCarWithAll`, `constructCheapCar`) sin conocer la clase concreta del builder ni los detalles de `Car`.

## Beneficios y cómo se reflejan en el código

### Legibilidad y claridad
Cada llamada `setMotor("V8")` describe explícitamente qué atributo se configura, a diferencia de `new Car("V8", ...)` donde el significado de cada parámetro depende del orden. El Director organiza la construcción en métodos con nombre semántico.

### Inmutabilidad
`Car` declara todos sus atributos como `private final` y no expone setters. Solo existe un constructor que recibe todos los parámetros. Una vez creado por `getCar()`, el objeto no puede modificarse.

### Flexibilidad
`constructCheapCar()` omite `sunroof` y `gps` sin necesidad de crear un constructor alternativo — `CarBuilder` los inicializa como `""` por defecto. Se puede construir cualquier subconjunto de atributos usando los mismos métodos `set*()`.

### Separación de construcción y representación
El Director depende solo de la interfaz `Builder`, no de `CarBuilder` ni de `Car`. El builder concreto decide cómo ensamblar el producto final. Si en el futuro se desea un builder distinto (ej. `SUVBuilder`), basta con implementar la misma interfaz y el Director funcionará sin cambios.
