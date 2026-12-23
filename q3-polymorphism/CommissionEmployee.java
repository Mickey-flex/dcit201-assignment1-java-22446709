//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION3: POLYMORPHISM

public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate){
        super(name, staffId, baseSalary);
    }

    @Override
    public double calculatePay(){
        return super.calculatePay() + (salesTotal * commissionRate);
    }

    @Override
    public String getRole(){
        return  "Commission";
    }

    public double getSalesTotal() {
        return salesTotal;
    }
}
