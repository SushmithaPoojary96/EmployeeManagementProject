package model;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import model.Employee;

public class EmployeeTest {

    @Test
    public void testEmployeeName() {

        // Create Employee object
        Employee employee = new Employee();

        // Set Name
        employee.setName("Sushmitha");

        // Verify Name
        assertEquals("Sushmitha", employee.getName());

    }

}