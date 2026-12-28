//Name: Bess Edudzi Doe-Dartey
//Index Number: 22482413
//Question Number: 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsBody = "Faculty notice: Your end-of-semester lab practical schedule has been "
                + "published on the student portal. Please bring your student ID card and safety "
                + "goggles to the workshop before 08:00 AM.";

        service.add(new SmsNotification("0241234567", "Quiz at 10 AM in Room B2."));
        service.add(new SmsNotification("0559876543", longSmsBody)); // > 160 chars (2 blocks -> GHS 0.10)
        service.add(new SmsNotification("12345", "Invalid phone SMS")); // invalid
        service.add(new EmailNotification("student@dti.edu.gh", "Welcome to the new semester! Please review the syllabus."));
        service.add(new EmailNotification("broken-email", "Should fail validation")); // invalid
        service.add(new PushNotification("tok_98a7b6c5d4e3", "New grade posted for Robotics."));
        service.add(new PushNotification("short_tok", "Should fail token check")); // invalid

        System.out.println("=== Sending All Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-30 08:00");
    }
}
