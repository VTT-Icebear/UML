import java.util.ArrayList;
import java.util.List;

public class User {

    private String name;
    private String id;
    private String email;

    private List<Subscription> subscriptions;

    public User(String name, String id, String email) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.subscriptions = new ArrayList<>();
    }

    public void register(Subscription subscription) {
        subscriptions.add(subscription);
    }

    public void unsubscribe(Subscription subscription) {
        subscriptions.remove(subscription);
    }
}