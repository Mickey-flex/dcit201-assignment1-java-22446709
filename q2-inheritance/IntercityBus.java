//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION2: INHERITANCE

public class IntercityBus extends Vehicle{
    private String company;

    IntercityBus(String registrationNumber, int capacity, double baseFare, String company){
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails(){
        return  super.getDetails() + " | Company: " + company;
    }
}
