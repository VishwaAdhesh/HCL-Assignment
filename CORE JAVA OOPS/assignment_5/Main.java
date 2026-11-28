import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int employeeType = sc.nextInt();

        Employee emp;
        double baseAmount;

        if (employeeType == 1) {
            String employeeName = sc.next();
            double basicSalary = sc.nextDouble();
            int rating = sc.nextInt();
            emp = new TechnicalEmployee(employeeName, basicSalary, rating);
            baseAmount = basicSalary;
        } else {
            String employeeName = sc.next();
            double salesAmount = sc.nextDouble();
            emp = new SalesEmployee(employeeName, salesAmount);
            baseAmount = salesAmount;
        }

        double bonus = emp.calculateBonus();
        double totalEarnings = baseAmount + bonus;

        System.out.println("Employee Name: " + emp.getEmployeeName());
        System.out.printf("Bonus: %.2f%n", bonus);
        System.out.printf("Total Earnings: %.2f%n", totalEarnings);
        sc.close();
    }
}
