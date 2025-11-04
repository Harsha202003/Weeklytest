<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.*, com.Weeklytest.bean.AssessmentDto" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <th>Id</th>
            <th>course</th>
            <th>concept</th>
            <th>assessmentLink</th>
        </tr>
        <%
            List<AssessmentDto> students = (List<AssessmentDto>) request.getAttribute("user");
            if (students != null && !students.isEmpty()) {
                for (AssessmentDto s : students) {
        %>
        <tr>
            <td><%= s.getId() %></td>
            <td><%= s.getCourse() %></td>
            <td><%= s.getConcept() %></td>
            <td><a><%= s.getLink() %></a></td>
        </tr>
        <%      }
            } else {
        %>
        <tr><td colspan="4">No records found</td></tr>
        
        <% } %>
        
    </table>
    <button onclick="location.href='search1.html'">Search result</button>
</body>
</html>