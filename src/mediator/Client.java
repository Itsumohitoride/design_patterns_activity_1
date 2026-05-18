package mediator;

public class Client {
    public static void main(String[] args) {
        Chat chat = new Chat("General");

        User alice = new User("Alice", chat);
        User bob = new User("Bob", chat);
        User charlie = new User("Charlie", chat);

        chat.addUser(alice);
        chat.addUser(bob);
        chat.addUser(charlie);

        alice.send("Hola a todos!");
        bob.send("Hey Alice!");
        charlie.send("Buenas, gente");
    }
}
