//Name: Bess Edudzi Doe-Dartey
//Index Number: 22482413
//Question Number: 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int atIndex = r.indexOf('@');
        if (atIndex <= 0) {
            return false;
        }
        int dotIndex = r.indexOf('.', atIndex + 1);
        return dotIndex > atIndex + 1 && dotIndex < r.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[EMAIL] Scheduled for %s to %s", dateTime, getRecipient());
    }
}
