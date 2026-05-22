# Justificación ejercicio 1

En el primer ejercicio se nos presenta el problema de poderle brindar al usuario personalizar y ordernar un automovil, ya que no queremos crear multiples clases para cada tipo de automovil. En este problema solo contamos con una sola clase que en si representa la estructura general de un automovil el cual puedes ser configurado de multiples maneras. 

Con el patrón builder podemos construir objetos complejos paso a paso, utilizando un director para definir el orden en que se deben construir los diferentes componentes del automovil y luego obtener el objeto resultante, este patrón tambien nos da la flexibilidad de cambiar el orden de construcción de los componentes sin necesidad de modificar la clase del automovil y gracias a la clase "Director" podemos definir recetas din que el cliente sepa los detalles internos del automovil.

En un principio pensamos que podiamos usar el patrón factory o abstract factory pero el problema con estos patrones es que estos nos ayudan a crear grupos o familias de objetos relacionados pero en este caso solo tenemos una clase, la clase Automovil.
