import java.util.*;

interface Subscriber {
    void update(String news);
}

class User implements Subscriber {
    private String userName;
    public User(String userName) {
        this.userName = userName;
    }
    public void update(String news) {
        System.out.println(userName + " received: " + news);
    }
}

class NewsAgency {
    private List<Subscriber> subscribers = new ArrayList<>();
    public void addSubscriber(Subscriber s) {
        subscribers.add(s);
    }
    public void publish(String news) {
        for (Subscriber s : subscribers) {
            s.update(news);
        }
    }
}

public class Behavioral2_ObserverDemo {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();
        agency.addSubscriber(new User("Alice"));
        agency.addSubscriber(new User("Bob"));
        agency.publish("Breaking News: Observer Pattern Implemented!");
    }
}

// A news agency automatically notifies all subscribed users whenever new news is published.