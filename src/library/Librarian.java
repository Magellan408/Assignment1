package library;

public class Librarian {
    private String name;
    private int yearsWorked;
    private double salary;
    private boolean onShift;

    public Librarian() {
        this.name = "Unknown";
        this.yearsWorked = 0;
        this.salary = 150000;
        this.onShift = false;
    }

    public Librarian(String name, int yearsWorked, double salary, boolean onShift) {
        this.name = name;
        this.yearsWorked = yearsWorked;
        this.salary = salary;
        this.onShift = onShift;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYearsWorked() {
        return yearsWorked;
    }

    public void setYearsWorked(int yearsWorked) {
        if (yearsWorked >= 0) {
            this.yearsWorked = yearsWorked;
        } else {
            System.out.println("Experience cannot be negative");
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary must be positive");
        }
    }

    public boolean isOnShift() {
        return onShift;
    }

    public void setOnShift(boolean onShift) {
        this.onShift = onShift;
    }

    public double getBonus() {
        if (yearsWorked >= 5) {
            return salary * 0.2;
        }
        return salary * 0.1;
    }

    public void increaseSalary(double amount) {
        if (amount > 0) {
            salary += amount;
            System.out.println(name + " new salary: " + salary);
        } else {
            System.out.println("Increase amount must be positive");
        }
    }
}