<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display All</title>
</head>
<body>
<h2>All Records</h2>
<table border="1" cellpadding="5" cellspacing="0">
   <thead>
     <tr>
       <th>ID</th>
       <th>Name</th>
       <th>Salary</th>
       <th>Address</th>
     </tr>
   </thead>
   <tbody>
    <c:forEach items="${list}" var="sub"> 
     <tr> 
     <td>${sub.id}</td>
      <td>${sub.name}</td> 
      <td>${sub.salary}</td>
       <td>${sub.address}</td> 
       </tr> 
       </c:forEach>
   </tbody>
</table>
</body>
</html>
