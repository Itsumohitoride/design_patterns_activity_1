package bridge;

import bridge.notifications.Alert;
import bridge.notifications.Confirmation;
import bridge.notifications.Message;
import bridge.notifications.Warning;
import bridge.platforms.Desktop;
import bridge.platforms.Mobile;
import bridge.platforms.Web;

public class Client {
    public static void main(String[] args) {
        Desktop desktop = new Desktop();
        Mobile mobile = new Mobile();
        Web web = new Web();

        System.out.println("=== Notificaciones en Desktop ===");
        Message msg = new Message(desktop, "Hola usuario", 10, 10, 300, 100);
        msg.draw();

        Alert alert = new Alert(desktop, "¡Actualización disponible!", 50, 50, 400, 150);
        alert.draw();

        Confirmation confirm = new Confirmation(desktop, "¿Desea guardar cambios?", 100, 200, 350, 120);
        confirm.draw();

        Warning warn = new Warning(desktop, "Batería baja", 20, 500, 250, 80);
        warn.draw();

        System.out.println("\n=== Notificaciones en Mobile ===");
        Message msgMobile = new Message(mobile, "Nuevo mensaje", 0, 0, 320, 80);
        msgMobile.draw();

        Alert alertMobile = new Alert(mobile, "Actualización disponible", 0, 100, 320, 120);
        alertMobile.draw();

        Confirmation confirmMobile = new Confirmation(mobile, "¿Continuar?", 0, 300, 320, 100);
        confirmMobile.draw();

        Warning warnMobile = new Warning(mobile, "Datos móviles desactivados", 0, 450, 320, 60);
        warnMobile.draw();

        System.out.println("\n=== Notificaciones en Web ===");
        Message msgWeb = new Message(web, "Bienvenido", 200, 100, 500, 100);
        msgWeb.draw();

        Confirmation confirmWeb = new Confirmation(web, "¿Cerrar sesión?", 400, 400, 350, 120);
        confirmWeb.draw();
    }
}
