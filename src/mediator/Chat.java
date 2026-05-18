package mediator;

import java.util.ArrayList;
import java.util.List;

public class Chat implements ChatMediator{
    private final String roomName;
    private final List<User> users;

    public Chat(String roomName) {
        this.roomName = roomName;
        this.users = new ArrayList<>();
    }

    @Override
    public void sendMessage(String message, User sender) {
        for (User user : users) {
            if (user != sender) {
                user.receive(message, sender);
            }
        }
    }

    @Override
    public void addUser(User user) {
        users.add(user);
        System.out.println("  [Chat" + roomName + "] " + user.getName() + " entr\u00f3 al chat");
        for (User u : users) {
            if (u != user) {
                u.notifyJoined(user);
            }
        }
    }
}
