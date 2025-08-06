package repository;

import data.Data;
import model.Employee;
import java.util.List;

public class EmployeeRepository {
    public List<Employee> getAllEmployees() {
        return Data.employees;
    }

    public void addEmployee(Employee employee) {
        Data.employees.add(employee);
    }
}
