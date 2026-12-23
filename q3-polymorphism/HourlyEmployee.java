//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION3: POLYMORPHISM

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double monthlySalary, double hourlyRate){
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay(){
        if (hoursWorked <= 160){
            return hoursWorked * hourlyRate;
        } else {
            return (160 * hourlyRate) + ((hoursWorked - 160) * hourlyRate * 1.5);
        }
    }

    @Override
    public String getRole(){
        return "Hourly";
    }

}
