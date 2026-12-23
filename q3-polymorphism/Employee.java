//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION3: POLYMORPHISM

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary){
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay(){
        return monthlySalary;
    }

    public String getRole(){
        return "Salaried";
    }

    @Override
    public String toString(){
        return "Staff ID: " + staffId
                + "\nName: " + name
                + "\nRole: " + getRole()
                + "\nPay: GHS " + calculatePay();
    }
}
