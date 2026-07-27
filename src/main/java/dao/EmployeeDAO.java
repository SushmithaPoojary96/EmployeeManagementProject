package dao;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

import model.Employee;
import util.MongoDBConnection;

public class EmployeeDAO {

    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public EmployeeDAO() {

        database = MongoDBConnection.getDatabase();
        collection = database.getCollection("employees");

    }

    // Add Employee
    public void addEmployee(Employee employee) {

        Document doc = new Document("name", employee.getName())
                .append("email", employee.getEmail())
                .append("department", employee.getDepartment())
                .append("salary", employee.getSalary());

        collection.insertOne(doc);

    }

    // View All Employees
    public List<Employee> getAllEmployees() {

        List<Employee> employeeList = new ArrayList<>();

        for (Document doc : collection.find()) {

            Employee employee = new Employee();

            employee.setId(doc.getObjectId("_id").toHexString());
            employee.setName(doc.getString("name"));
            employee.setEmail(doc.getString("email"));
            employee.setDepartment(doc.getString("department"));
            employee.setSalary(doc.getDouble("salary"));

            employeeList.add(employee);

        }

        return employeeList;

    }

    // Get Employee By Id
    public Employee getEmployeeById(String id) {

        Document doc = collection.find(
                Filters.eq("_id", new ObjectId(id))).first();

        if (doc != null) {

            Employee employee = new Employee();

            employee.setId(doc.getObjectId("_id").toHexString());
            employee.setName(doc.getString("name"));
            employee.setEmail(doc.getString("email"));
            employee.setDepartment(doc.getString("department"));
            employee.setSalary(doc.getDouble("salary"));

            return employee;

        }

        return null;

    }

    // Update Employee
    public void updateEmployee(Employee employee) {

        Document updatedData = new Document("name", employee.getName())
                .append("email", employee.getEmail())
                .append("department", employee.getDepartment())
                .append("salary", employee.getSalary());

        Document updateObject = new Document("$set", updatedData);

        collection.updateOne(
                Filters.eq("_id", new ObjectId(employee.getId())),
                updateObject);

    }

    // Delete Employee
    public void deleteEmployee(String id) {

        collection.deleteOne(
                Filters.eq("_id", new ObjectId(id)));

    }

}