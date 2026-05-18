package bridge.notifications;

import bridge.platforms.Platform;

public class Alert extends Notification {
    private String label;
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public Alert(Platform platform, String label, int x, int y, int width, int height) {
        super(platform);
        this.label = label;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println();
        platform.renderNotification("Alert", x, y, width, height);
        System.out.println("  [Alert] " + label);
    }
}
