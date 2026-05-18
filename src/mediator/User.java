package mediator;

public class User {
    protected String name;
    protected ChatMediator mediator;

    public User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public void send(String message) {
        System.out.println("\n" + name + " sends: \"" + message + "\"");
        mediator.sendMessage(message, this);
    }

    public void receive(String message, User sender) {
        System.out.println("  -> " + name + " received from " + sender.getName() + ": \"" + message + "\"");
    }

    public void notifyJoined(User user) {
        System.out.println("  -> " + name + " sees: " + user.getName() + " joined the chat");
    }

}
