import java.util.ArrayList;
import java.util.List;

interface Employee {
    String getName();
    double calculateSalary();
}

class FullTimeEmployee implements Employee {
    private String name;
    private double monthlySalary;

    public FullTimeEmployee(String name, double monthlySalary) {
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee implements Employee {
    private String name;
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String name, double hourlyRate, int hoursWorked) {
        this.name = name;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public String getName() {
        return name;
    }

    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee implements Employee {
    private String name;
    private double contractAmount;

    public ContractEmployee(String name, double contractAmount) {
        this.name = name;
        this.contractAmount = contractAmount;
    }

    public String getName() {
        return name;
    }

    public double calculateSalary() {
        return contractAmount;
    }
}

public class Task4 {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new FullTimeEmployee("Alice", 5000));
        employees.add(new PartTimeEmployee("Bob", 20, 80));
        employees.add(new ContractEmployee("Charlie", 3000));

        System.out.println("===== Payroll Report =====");

        double totalPayroll = 0;

        for (Employee emp : employees) {
            double salary = emp.calculateSalary();
            System.out.println("Name: " + emp.getName() +
                               " | Salary: $" + salary);
            totalPayroll += salary;
        }

        System.out.println("--------------------------");
        System.out.println("Total Payroll: $" + totalPayroll);
    }
}