package session11.btvn;

public class PartTimeEmployee extends Employee {
    int workingHours;
    double hourlyRate;
    public PartTimeEmployee(int id, String name, int workingHours, double hourlyRate) {
        super(id, name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Working hours: " + workingHours);
        System.out.println("Hourly rate: " + hourlyRate);
    }
}
