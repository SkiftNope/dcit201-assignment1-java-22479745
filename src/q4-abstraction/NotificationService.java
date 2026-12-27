// Name: Ralph Caesar Johnson Jnr.
// Student ID: 22479745
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;


public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {

        double totalCost = 0.0;

        for (Notification n : notifications) {

            System.out.println(n.send());

            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {

        for (Notification n : notifications) {

            if (n.isValidRecipient() && n instanceof Schedulable) {

                Schedulable s = (Schedulable) n;

                System.out.println(s.schedule(dateTime));
            }
        }
    }
}