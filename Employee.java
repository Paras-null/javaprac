public class Employee {
    String name,id;
    int ms;

Employee (String name, String id, int ms) {
    this.name = name;
    this.id = id;
    this.ms = ms;
}
public int yearlySalary() {
    return ms * 12;
}
public String getDetails() {
    return "Name: " + name + ", ID: " + id + ", Monthly Salary: " + ms;
}
}

class Teacher extends Employee{
    int num;
    Teacher(String name, String id, int ms, int num) {
        super(name, id, ms);
        this.num = num;
    }

    @Override 
public int yearlySalary() {
        return super.yearlySalary() + (num * 1000);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Number of Classes: " + num + ", Yearly Salary: " + yearlySalary();
    }
}
    class Test
    {
        public static void main(String[] args) {
            Employee e = new Employee("Jane Smith", "E456", 2500);
            System.out.println(e.getDetails());
            Teacher t = new Teacher("John Doe", "T123", 3000, 5);
            System.out.println(t.getDetails());

        }
    }


