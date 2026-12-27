// Name: Ralph Caesar Johnson Jnr.
// Student ID: 22479745
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {

        super(recipient, message);
    }

    @Override
    public String getChannel() {

        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {

        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {

        int messageLength = getMessage().length();

        double numberOfMessages = Math.ceil(messageLength / 160.0);

        return numberOfMessages * 0.05;
    }

    @Override
    public String schedule(String dateTime) {

        return "SMS to " + getRecipient()
                + " scheduled for " + dateTime;
    }
}