package bridge.platforms;

public class Web implements Platform{
    @Override
    public void renderNotification(String notificationType, int x, int y, int width, int height) {
        System.out.println("  [Web] Dibujando " + notificationType + " en (" + x + "," + y + ") tamaño " + width + "x" + height);
    }
}
