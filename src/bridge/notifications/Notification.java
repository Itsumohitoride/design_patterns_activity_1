package bridge.notifications;

import bridge.platforms.Platform;

abstract class Notification {
    protected Platform platform;

    public Notification(Platform platform) {
        this.platform = platform;
    }

    public abstract void draw();
}
