// Name: Ralph Caesar Johnson Jnr.
// Student ID: 22479745
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        // Create the notification service
        NotificationService service = new NotificationService();

        // 1. Valid SMS notification
        service.add(new SmsNotification(
                "0244784567",
                "Welcome to our student notification service!"
        ));

        // 2. Valid email notification
        service.add(new EmailNotification(
                "kwesi@gmail.com",
                "Your registration was successful."
        ));

        // 3. Valid push notification
        service.add(new PushNotification(
                "tok_12345678",
                "You have a new assignment."
        ));

        // 4. Invalid SMS recipient
        service.add(new SmsNotification(
                "244784567",
                "This notification has an invalid recipient."
        ));

        // 5. SMS notification longer than 160 characters
        service.add(new SmsNotification(
                "0244784567",
                "This is a long SMS message created to test the notification system. "
                        + "It contains more than one hundred and sixty characters so that "
                        + "the system will charge for two SMS messages instead of one. "
                        + "This helps us verify that the SMS cost calculation works correctly."
        ));

        // Send all notifications
        System.out.println("SENDING NOTIFICATIONS...");

        double totalCost = service.sendAll();

        System.out.printf(
                "%nTotal notification cost: GHS %.2f%n",
                totalCost
        );

        // Schedule all valid schedulable notifications
        System.out.println("\nSCHEDULING NOTIFICATIONS...");

        service.scheduleAll("2027-01-15 09:00");

        System.out.println("\nNotification testing completed.");
    }
}