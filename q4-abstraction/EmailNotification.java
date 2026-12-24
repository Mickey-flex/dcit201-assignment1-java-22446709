//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION4: ABSTRACTION

public class EmailNotification extends Notification implements Schedulable{
    public EmailNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        int atPosition = getRecipient().indexOf("@");
        int dotPosition = getRecipient().lastIndexOf(".");
        return atPosition > 0 && dotPosition > atPosition;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }
}
