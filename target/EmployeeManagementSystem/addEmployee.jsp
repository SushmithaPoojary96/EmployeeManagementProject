<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Add Employee</title>

<style>

body{

    font-family: Arial;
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

    background:green;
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

<div class="container">

<h2>Add Employee</h2>

<form action="EmployeeController" method="post">

<input type="hidden" name="action" value="add">

<label>Name</label>

<input type="text"
       name="name"
       required>

<label>Email</label>

<input type="email"
       name="email"
       required>

<label>Department</label>

<input type="text"
       name="department"
       required>

<label>Salary</label>

<input type="number"
       name="salary"
       required>

<input type="submit"
       value="Add Employee">

</form>

<br>

<a href="index.jsp">
Back to Home
</a>

</div>

</body>

</html>