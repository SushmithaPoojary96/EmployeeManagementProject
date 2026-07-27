package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class EmployeeTest2 {

    @Test
    public void testEmployeeConstructor() {

        Employee emp = new Employee(
                "101",
                "Sushmitha",
                "sush@gmail.com",
                "IT",
                50000.0);

        assertEquals("101", emp.getId());
        assertEquals("Sushmitha", emp.getName());
        assertEquals("sush@gmail.com", emp.getEmail());
        assertEquals("IT", emp.getDepartment());
        assertEquals(50000.0, emp.getSalary());

    }
}