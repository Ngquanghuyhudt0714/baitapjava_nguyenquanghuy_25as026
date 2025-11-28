package Ex1_4;

public class Employee {
    private int id;
    private String firstname;
    private String lastname;
    private int Salary;

    public Employee(int id, String firstname, String lastname, int salary) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.Salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public int getSalary() {
        return Salary;
    }

    public void setSalary(int salary) {
        Salary = salary;
    }
    public int raiseSalary(int percent) {
        Salary += Salary * percent / 100;
        return Salary;
    }
    @Override
    public String toString() {
        return "Employee[id=" + id + ",name=" + lastname + ",salary=" + Salary + "]";
    }
}
