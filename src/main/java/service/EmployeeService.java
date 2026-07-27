package service;

import java.util.List;

import dao.EmployeeDAO;
import model.Employee;

public class EmployeeService {

    EmployeeDAO dao = new EmployeeDAO();

    // Add Employee
    public void addEmployee(Employee employee) {
        dao.addEmployee(employee);
    }

    // View All Employees
    public List<Employee> getAllEmployees() {
        return dao.getAllEmployees();
    }

    // Get Employee By Id
    public Employee getEmployeeById(String id) {
        return dao.getEmployeeById(id);
    }

    // Update Employee
    public void updateEmployee(Employee employee) {
        dao.updateEmployee(employee);
    }

    // Delete Employee
    public void deleteEmployee(String id) {
        dao.deleteEmployee(id);
    }

}