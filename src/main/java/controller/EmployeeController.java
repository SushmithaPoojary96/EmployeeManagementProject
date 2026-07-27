package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Employee;
import service.EmployeeService;

@WebServlet("/EmployeeController")
public class EmployeeController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    EmployeeService service = new EmployeeService();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {

        case "list":

            List<Employee> employees = service.getAllEmployees();

            request.setAttribute("employees", employees);

            request.getRequestDispatcher("viewEmployees.jsp")
                   .forward(request, response);

            break;

        case "delete":

            String deleteId = request.getParameter("id");

            service.deleteEmployee(deleteId);

            response.sendRedirect("EmployeeController?action=list");

            break;

        case "edit":

            String editId = request.getParameter("id");

            Employee employee = service.getEmployeeById(editId);

            request.setAttribute("employee", employee);

            request.getRequestDispatcher("editEmployee.jsp")
                   .forward(request, response);

            break;

        default:

            response.sendRedirect("EmployeeController?action=list");

        }

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("add".equals(action)) {

            Employee employee = new Employee();

            employee.setName(request.getParameter("name"));
            employee.setEmail(request.getParameter("email"));
            employee.setDepartment(request.getParameter("department"));
            employee.setSalary(
                    Double.parseDouble(request.getParameter("salary")));

            service.addEmployee(employee);

            System.out.println("Employee Added Successfully");

            response.sendRedirect("EmployeeController?action=list");

        }

        else if ("update".equals(action)) {

            Employee employee = new Employee();

            employee.setId(request.getParameter("id"));
            employee.setName(request.getParameter("name"));
            employee.setEmail(request.getParameter("email"));
            employee.setDepartment(request.getParameter("department"));
            employee.setSalary(
                    Double.parseDouble(request.getParameter("salary")));

            service.updateEmployee(employee);

            response.sendRedirect("EmployeeController?action=list");

        }

    }

}