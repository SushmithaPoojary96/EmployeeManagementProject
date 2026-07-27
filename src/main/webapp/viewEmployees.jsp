<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="model.Employee"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>View Employees</title>

<style>

body{

    font-family:Arial;
    background:#f2f2f2;
}

.container{

    width:90%;
    margin:auto;
    margin-top:30px;
}

table{

    width:100%;
    border-collapse:collapse;
    background:white;
}

table,th,td{

    border:1px solid black;
}

th{

    background:blue;
    color:white;
    padding:10px;
}

td{

    padding:10px;
    text-align:center;
}

a{

    text-decoration:none;
    padding:5px 10px;
}

.edit{

    background:orange;
    color:white;
}

.delete{

    background:red;
    color:white;
}

.add{

    background:green;
    color:white;
    padding:10px 15px;
}

.home{

    background:black;
    color:white;
    padding:10px 15px;
}

</style>

</head>

<body>

<div class="container">

<h2>Employee List</h2>

<br>

<a class="add" href="addEmployee.jsp">Add Employee</a>

<a class="home" href="index.jsp">Home</a>

<br><br>

<table>

<tr>

<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Department</th>
<th>Salary</th>
<th>Edit</th>
<th>Delete</th>

</tr>

<%

List<Employee> employees =
(List<Employee>)request.getAttribute("employees");

if(employees!=null){

for(Employee employee : employees){

%>

<tr>

<td><%= employee.getId() %></td>

<td><%= employee.getName() %></td>

<td><%= employee.getEmail() %></td>

<td><%= employee.getDepartment() %></td>

<td><%= employee.getSalary() %></td>

<td>

<a class="edit"
href="EmployeeController?action=edit&id=<%=employee.getId()%>">

Edit

</a>

</td>

<td>

<a class="delete"
href="EmployeeController?action=delete&id=<%=employee.getId()%>">

Delete

</a>

</td>

</tr>

<%

}

}

%>

</table>

</div>

</body>

</html>