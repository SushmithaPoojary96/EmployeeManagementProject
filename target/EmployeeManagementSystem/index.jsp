<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Employee Management System</title>

<style>

body{
    font-family: Arial;
    text-align:center;
    margin-top:100px;
}

a{

    text-decoration:none;
    background:blue;
    color:white;
    padding:10px 20px;
    border-radius:5px;
    margin:10px;
}

</style>

</head>

<body>

<h1>Employee Management System</h1>

<br><br>

<a href="addEmployee.jsp">
Add Employee
</a>

<a href="EmployeeController?action=list">
View Employees
</a>

</body>

</html>