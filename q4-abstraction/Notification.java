/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 4: Abstraction
*/

public abstract class Notification {

    private final String recipient;
    private final String message;

    // Constructor
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Get recipient
    public String getRecipient() {
        return recipient;
    }

    // Get message
    public String getMessage() {
        return message;
    }

    // Abstract methods
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // Send notification
    public final String send() {

        if (!isValidRecipient()) {
            return "Failed: Invalid recipient.";
        }

        String shortMessage = message;

        if (message.length() > 30) {
            shortMessage = message.substring(0, 30) + "...";
        }

        return "Channel: " + getChannel()
                + " | Recipient: " + recipient
                + " | Message: " + shortMessage
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}
