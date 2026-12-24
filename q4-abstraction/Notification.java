//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION4: ABSTRACTION

public abstract class Notification {
    private final String recipient;
    private final String message;

    public  Notification(String recipient, String message){
        this.recipient = recipient;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String getRecipient() {
        return recipient;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send(){
        if (!isValidRecipient()) {
        return "FAILED: INVALID RECIPIENT";
        }

        String preview = message;

        if (message.length() > 30){
            preview = message.substring(0, 30) + "---";
        }
        return "Channel: " + getChannel()
               + ", Recipient:" + recipient
               + ", Message: " + message
               + ", Cost: GHS " + getCost();
    }
}
