//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION3: POLYMORPHISM

public class PayrollTest {
    public static void main(String[] args) {

        // Create one of each employee type
        Employee salaried = new Employee("Michael", "ST001", 4000.0);

        Employee hourly = new HourlyEmployee("Kojo", "ST002", 20.0, 180);

        Employee commission = new CommissionEmployee("Ama", "ST003", 3000.0, 10000.0, 0.05);

        Employee intern = new Intern("Abena", "ST004");

            // Store all employees in one Employee array
        Employee[] staff = {salaried, hourly, commission, intern};

            // Print details of every employee
        System.out.println("===== EMPLOYEE DETAILS =====");

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println("----------------------");
        }

            // Print total payroll
        System.out.println("Total Payroll: GHS " + Payroll.totalPayroll(staff));

            // Print both versions of the bonus
        System.out.println("\n===== BONUS CALCULATIONS =====");

        System.out.println("10% Bonus for Michael: GHS " + Payroll.calculateBonus(salaried));

        System.out.println("15% Bonus for Michael: GHS " + Payroll.calculateBonus(salaried, 15));

            // Describe every employee
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}

