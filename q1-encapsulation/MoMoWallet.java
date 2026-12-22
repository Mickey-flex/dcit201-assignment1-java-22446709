//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION1: ENCAPSULATION

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!pin.matches("\\d{4}")){
            throw new IllegalArgumentException("PIN must contain exactly 4 digits");
        }
        if (!phoneNumber.matches("0\\d{9}")){
            throw new IllegalArgumentException("Invalid Phone Number");
        }
        this.balance = 0.0;
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }
    public boolean deposit(double amount){
        if ( amount <=0) {
            return false;
        }
        balance = balance + amount;
        transactionCount ++ ;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if(!pin.equals(this.pin)) {
            return false;
        }
        if(0 >= amount){
            return false;
        }
        if (amount > balance){
            return false;
        }
        if(withdrawnToday + amount > DAILY_LIMIT){
            return false;
        }
        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin){
        if (to == null){
            return false;
        }
        if (to == this){
            return false;
        }
        if (withdraw(amount, pin)){
            to.deposit(amount);
            return true;
        }
        return false;
    }
    public boolean changePin(String oldPin, String newPin){
        if (!oldPin.equals(this.pin)){
            return false;
        }
        if (!newPin.matches("\\d{4}")){
            return false;
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }
    public String getMaskedPhone(){
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString(){
        return ownerName + " (" + getMaskedPhone() + "): GHS" + String.format("%.2f", balance);
    }
}
