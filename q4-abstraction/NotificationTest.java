//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION4: ABSTRACTION

public class NotificationTest {
    public static void main(String[] args){
        NotificationService service = new NotificationService();

        String longMessage = "Dear students, please be informed that there would be no class tomorrow"
                + "due to the impending festive season. School reopens on the 4th of January";

        service.add(new SmsNotification("0241234567", "Your lecture starts at 9 AM."));
        service.add(new EmailNotification("michaelgyamena4@gmail.com", "Your results are ready."));
        service.add(new PushNotification("tok_123456789", "New announcement available."));
        service.add(new SmsNotification("1234567890", "Invalid phone number."));
        service.add(new SmsNotification("0551234567", longMessage));

        System.out.println("--- SENDING NOTIFICATIONS ---");

        double totalCost = service.sendAll();

        System.out.println("\nTotal notification cost: GHS "
                + String.format("%.2f", totalCost));

        System.out.println("\n--- SCHEDULING NOTIFICATIONS ---");

        service.scheduleAll("25/12/2026 09:00");
    }
}
