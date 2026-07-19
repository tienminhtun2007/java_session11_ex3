package session11.btvn;

public class FullTimeEmployee extends Employee implements Employee.BonusEligible {
    double baseSalary;
    public FullTimeEmployee(int id, String name, double baseSalary) {
        super(id, name);
        this.baseSalary = baseSalary;
    }
    @Override
    public double calculateBonus() {
        return baseSalary * 0.1;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Base salary: " + baseSalary);
    }
}
