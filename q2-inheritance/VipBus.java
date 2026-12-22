//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION2: INHERITANCE

public class VipBus extends IntercityBus{
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public String getDetails(){
        return  super.getDetails() + " | Wi-Fi: " + hasWifi;
    }
}
