/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 4: Abstraction
*/

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    // Return notification channel
    @Override
    public String getChannel() {
        return "Push Notification";
    }

    // Validate push token
    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().startsWith("tok_")
                && getRecipient().length() >= 12;
    }

    // Push notifications are free
    @Override
    public double getCost() {
        return 0.00;
    }
}