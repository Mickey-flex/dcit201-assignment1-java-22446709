//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION3: POLYMORPHISM

public class Payroll {
    //CALCULATE TOTAL PAYROLL OF ALL STAFF
    public static double totalPayroll(Employee[] staff){
        double total = 0;

        for(Employee employee: staff){
            total = total + employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e){
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent){
        return e.calculatePay()* (percent/ 100);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {
            return e.getName() + " made sales of GHS "
                    + commission.getSalesTotal() + ".";

        } else if (e instanceof Intern) {
            return e.getName() + " is on a fixed stipend of GHS "
                    + e.calculatePay() + ".";

        } else {
            return e.getName() + " is a salaried employee.";
        }
    }
}
