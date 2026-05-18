package bridge.platforms;

public class Desktop implements Platform{
    @Override
    public void renderNotification(String notificationType, int x, int y, int width, int height) {
        System.out.println("  [Desktop] Dibujando " + notificationType + " en (" + x + "," + y + ") tamaño " + width + "x" + height);
    }
}
