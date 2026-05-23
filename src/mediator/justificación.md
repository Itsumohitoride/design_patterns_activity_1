# Justificación ejercicio 3 — Mediator

## Problema

Sin un mediador, cada usuario tendría que mantener referencias directas a todos los demás, lo que genera un sistema difícil de escalar y mantener. Si agregas o eliminas usuarios, debes actualizar muchas relaciones.

Para el ejercicio número tres el problema se presenta como usuarios de un chat grupal que necesitan comunicarse entre sí, la idea es que el sistema sea mantenible y eficiente. También se pide que los usuarios no mantengan referencias directas a los otros usuarios, lo que produce un acoplamiento. Para solucionar este problema decidimos usar el patrón mediator, el cual es un patrón de comportamiento. Con este patrón solucionamos el problema de que los usuarios tengan que "conocerse" entre sí y solo conozcan al mediador, el cual centraliza toda la lógica de distribución.

En este problema, el patrón observer parece una buena solución porque el ejercicio parece que tiene "emisores" y "receptores" pero en el patrón observer el usuario notificaría a sus observadores y en el problema la comunicación es de muchos a muchos, cualquier usuario puede comunicarse con los demás, además en el patrón observer cada usuario gestionaría su propia lista de suscriptores, lo que vuelve al problema de que cada usuario conoce a los demás.

## Solución propuesta

Se aplicó el patrón **Mediator** con tres participantes:

- **`ChatMediator`** (interfaz mediadora): define los métodos `sendMessage(String message, User sender)` y `addUser(User user)`.
- **`Chat`** (mediador concreto): implementa la interfaz, mantiene una lista `List<User> users` y distribuye los mensajes a todos los usuarios excepto al remitente. También notifica a los usuarios existentes cuando alguien nuevo se une.
- **`User`** (colega): clase concreta con atributos `name` y `mediator: ChatMediator`. Envía mensajes llamando a `mediator.sendMessage()` y recibe mensajes mediante `receive()`. No conoce a los demás usuarios.

El flujo de comunicación: `User.send()` → `mediator.sendMessage()` → `Chat` itera sobre `users` y llama `user.receive()` a cada uno excepto al remitente.

## Beneficios y cómo se reflejan en el código

### Facilita el mantenimiento
Agregar o eliminar usuarios no requiere modificar los demás. `chat.addUser(new User("Dave", chat))` funciona sin cambios en `User` o `Chat`. Los usuarios existentes no necesitan actualizar ninguna referencia.

### Mejor organización
La lógica de comunicación está centralizada en `Chat`, no dispersa en muchos objetos. Todo el enrutamiento de mensajes y notificaciones de ingreso/egreso se maneja desde un solo punto.

### Reduce la complejidad
Se evita una red enmarañada de interacciones punto a punto. Los usuarios solo conocen la interfaz `ChatMediator`, no a los demás participantes. La comunicación se vuelve lineal: `User` → `ChatMediator` → resto de `Users`.
