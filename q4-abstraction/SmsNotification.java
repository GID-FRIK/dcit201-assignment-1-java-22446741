/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 4: Abstraction
*/

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    // Return notification channel
    @Override
    public String getChannel() {
        return "SMS";
    }

    // Validate phone number
    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0[0-9]{9}");
    }

    // Calculate SMS cost
    @Override
    public double getCost() {
        int messageLength = getMessage().length();
        int parts = (messageLength + 159) / 160;

        return parts * 0.05;
    }

    // Schedule SMS
    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule SMS: Invalid phone number.";
        }

        return "SMS scheduled for " + dateTime;
    }
}
