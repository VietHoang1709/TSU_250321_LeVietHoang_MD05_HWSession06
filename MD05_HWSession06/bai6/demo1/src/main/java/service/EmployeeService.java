package service;

import model.Employee;
import repository.EmployeeRepository;
import java.util.List;

public class EmployeeService {
    private EmployeeRepository repository = new EmployeeRepository();

    public List<Employee> getAllEmployees() {
        return repository.getAllEmployees();
    }

    public void addEmployee(Employee employee) {
        repository.addEmployee(employee);
    }
}
