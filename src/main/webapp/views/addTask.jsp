<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 09/09/2025
  Time: 7:32 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>addTask</title>
</head>
<body>
<h3>Form Add Task</h3>
<form:form method="post" action="/task/add" modelAttribute="taskDtoCreate" enctype="multipart/form-data">
    <form:label path="task_name">task_name</form:label>
    <form:input path="task_name"/>
    <form:errors path="task_name"/><br>

    <form:label path="assigned_name">assigned_name</form:label>
    <form:input path="assigned_name"/>
    <form:errors path="assigned_name"/><br>

    <form:label path="attachment_url">attachment_url</form:label>
    <input type="file" name="attachment_url" id="attachment_url"><br>


    <form:label path="description">description</form:label>
    <form:input path="description"/>
    <form:errors path="description"/><br>

    <form:label path="due_date">due_date</form:label>
    <input type="date" name="due_date" id="due_date">
    <form:errors path="due_date"/><br>

    <form:label path="priority">priority</form:label>
    <form:input path="priority"/>
    <form:errors path="priority"/><br>

    <input type="submit" value="Create">
</form:form>
</body>
</html>
