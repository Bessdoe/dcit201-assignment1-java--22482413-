//Name: Bess Edudzi Doe-Dartey
//Index Number: 22482413
//Question Number: 4
public class SmsNotification extends Notification implements Schedulable {
    private static final int SMS_BLOCK_SIZE = 160;
    private static final double COST_PER_BLOCK = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        String msg = getMessage();
        if (msg == null || msg.isEmpty()) {
            return 0.0;
        }
        int blocks = (int) Math.ceil((double) msg.length() / SMS_BLOCK_SIZE);
        return blocks * COST_PER_BLOCK;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SMS] Scheduled for %s to %s", dateTime, getRecipient());
    }
}
