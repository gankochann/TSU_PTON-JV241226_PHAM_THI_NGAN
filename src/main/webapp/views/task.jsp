<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 09/09/2025
  Time: 7:24 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>task</title>
</head>
<body>
<h3>List Task</h3>
<table border="1px">
    <thead>
    <tr>
        <th>id</th>
        <th>task_name</th>
        <th>assigned_name</th>
        <th>attachment_url</th>
        <th>description</th>
        <th>due_date</th>
        <th>priority</th>
       <th>Action</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listTask}" var="task">
        <tr>
            <td>${task.id}</td>
            <td>${task.task_name}</td>
            <td>${task.assigned_name}</td>
            <td>
                <img src="${task.attachment_url}" alt="${task.task_name}" style="width: 50px ; height: 50px" >
            </td>
            <td>${task.description}</td>
            <td>${task.due_date}</td>
            <td>${task.priority}</td>
            <td>
                <a href="<%=request.getContextPath()%>/task/update?id=${task.id}">Sua</a>
                <a href="<%=request.getContextPath()%>/task/delete?id=${task.id}" onclick="return confirm('ban co chac muon xoa khong?')">Xoa</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<hr>
<a href="<%=request.getContextPath()%>/task/add">Create Task ...</a>
</body>
</html>
