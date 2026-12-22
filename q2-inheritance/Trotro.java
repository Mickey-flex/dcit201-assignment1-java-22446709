//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION2: INHERITANCE

public class Trotro extends Vehicle {
    private String route;

    Trotro(String registrationNumber, int capacity, double baseFare, String route){
     super(registrationNumber, capacity, baseFare);
     this.route = route;
    }

    @Override
    public double calculateFare(double km){
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route " + route;
    }
}
