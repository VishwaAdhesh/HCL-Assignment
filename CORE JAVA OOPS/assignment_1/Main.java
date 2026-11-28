import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int employeeType = sc.nextInt();
        int employeeId = sc.nextInt();
        String employeeName = sc.next();

        Employee emp;
        if (employeeType == 1) {
            double monthlySalary = sc.nextDouble();
            emp = new FullTimeEmployee(employeeId, employeeName, monthlySalary);
        } else {
            int workingDays = sc.nextInt();
            double dailyRate = sc.nextDouble();
            emp = new ContractEmployee(employeeId, employeeName, workingDays, dailyRate);
        }

        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Employee Name: " + emp.getEmployeeName());
        System.out.printf("Salary: %.2f%n", emp.calculateSalary());
        sc.close();
    }
}
