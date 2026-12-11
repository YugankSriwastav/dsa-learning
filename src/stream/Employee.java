package stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Employee {
    String name;
    int salary;

    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public static class StreamExample{
        public static void main(String[] args) {
            List<Employee> empName = new ArrayList<>();
            empName.add(new Employee("Yugank Sriwastav", 80000));
            empName.add(new Employee("Nayna Karn", 75000));
            empName.add(new Employee("Kavya Sharma",60000));
            empName.add(new Employee("Riddhi Saxena", 90000));


            // find the salary that employee have gerater than 40000

              List <Employee> employees =  empName.stream().filter(employee -> employee.getSalary() > 50000).toList();

        }
    }
}

