package bridge.notifications;

import bridge.platforms.Platform;

public class Warning extends Notification {
    private String label;
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public Warning(Platform platform, String label, int x, int y, int width, int height) {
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
        platform.renderNotification("Warning", x, y, width, height);
        System.out.println("  [Warning] " + label);
    }
}
