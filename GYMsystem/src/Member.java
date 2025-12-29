import java.util.ArrayList;

public class Member {
    private final String name;
    private final boolean isVIP;
    private Membership membership;
    private ArrayList<Notification> notifications = new ArrayList<>();

    public Member(String name, boolean isVIP) {
        this.name = name;
        this.isVIP = isVIP;
    }

    public String getName() {
        return name;
    }

    public boolean isVIP() {
        return isVIP;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public void addNotification(String message) {
        notifications.add(new Notification(message));
    }

    public ArrayList<Notification> getNotifications() {
        return notifications;
    }

}
