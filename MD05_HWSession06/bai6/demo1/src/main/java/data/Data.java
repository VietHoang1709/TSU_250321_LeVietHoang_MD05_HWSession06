package data;

import model.Employee;
import java.util.ArrayList;
import java.util.List;

public class Data {
    public static List<Employee> employees = new ArrayList<>();

    static {
        employees.add(new Employee("Nguyen Van A", "a@gmail.com", "Manager"));
        employees.add(new Employee("Tran Thi B", "b@gmail.com", "Developer"));
    }
}
