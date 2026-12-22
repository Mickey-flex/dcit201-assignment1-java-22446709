//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION2: INHERITANCE

public class Taxi extends Vehicle {
    private boolean airConditioned;

    Taxi(String registrationNumber, double baseFare, boolean airConditioned){
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km){
        double calculatedFare = super.calculateFare(km);

        if (airConditioned){
            calculatedFare = calculatedFare * 1.20;
        }
        return calculatedFare;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | Air Conditioned: " + airConditioned;
    }
}

