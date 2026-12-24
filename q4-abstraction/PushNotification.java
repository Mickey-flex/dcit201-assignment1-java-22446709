//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION4: ABSTRACTION

public class PushNotification extends Notification {
    public PushNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push Notification";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().startsWith("tok_")
                && getRecipient().length() >= 12;
    }

    @Override
    public double getCost() {
        return 0;
    }
}
