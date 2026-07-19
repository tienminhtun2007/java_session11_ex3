package session11.btvn;

public abstract class Employee {
    protected int id;
    protected String name;
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public abstract double calculateSalary();
    public void showInfo() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
    }
    public interface BonusEligible {
        public double calculateBonus();
    }
    public int getId() {return id};
    public void setId() { return this.id = id};
    public String getName() {return name};
    public void setName() {return this.name = name};
    public static void main (String[] args) {
        FullTimeEmployee employee1 = new FullTimeEmployee(1, "A", 10.2);
        PartTimeEmployee employee2 = new PartTimeEmployee(2, "B", 5, 8.8);
        Employee[] employees = {employee1, employee2};
        for (Employee employee : employees) {
            employee.showInfo();
            System.out.println("Salary: " + employee.calculateSalary());
            if (employee instanceof BonusEligible) {
                BonusEligible bonus = (BonusEligible) employee;
                System.out.println("Bonus: " + bonus.calculateBonus());
            } else {
                System.out.println("No bonus");
            }
            System.out.println();
        }
    }
}


