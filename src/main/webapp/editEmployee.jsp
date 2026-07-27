<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="model.Employee"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Edit Employee</title>

<style>

body{

    font-family:Arial;
    background:#f2f2f2;

}

.container{

    width:400px;
    margin:50px auto;
    background:white;
    padding:20px;
    border-radius:8px;

}

input{

    width:100%;
    padding:10px;
    margin:10px 0;

}

input[type=submit]{

    background:blue;
    color:white;
    border:none;
    cursor:pointer;

}

a{

    text-decoration:none;

}

</style>

</head>

<body>

<%

Employee employee=(Employee)request.getAttribute("employee");

%>

<div class="container">

<h2>Edit Employee</h2>

<form action="EmployeeController" method="post">

<input type="hidden" name="action" value="update">

<input type="hidden"
       name="id"
       value="<%=employee.getId()%>">

<label>Name</label>

<input type="text"
       name="name"
       value="<%=employee.getName()%>"
       required>

<label>Email</label>

<input type="email"
       name="email"
       value="<%=employee.getEmail()%>"
       required>

<label>Department</label>

<input type="text"
       name="department"
       value="<%=employee.getDepartment()%>"
       required>

<label>Salary</label>

<input type="number"
       name="salary"
       value="<%=employee.getSalary()%>"
       required>

<input type="submit"
       value="Update Employee">

</form>

<br>

<a href="EmployeeController?action=list">

Back to Employee List

</a>

</div>

</body>

</html>