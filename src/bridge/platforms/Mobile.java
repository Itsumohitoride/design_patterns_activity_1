package bridge.platforms;

public class Mobile implements Platform{
    @Override
    public void renderNotification(String notificationType, int x, int y, int width, int height) {
        System.out.println("  [Mobile] Dibujando " + notificationType + " en (" + x + "," + y + ") tamaño " + width + "x" + height);
    }
}
