<%@page import="dbconnections.studentconnections"%>
<%@page import="model.student"%>
<%@page import="java.util.List"%>
<%@page import="dao.studentdao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<table>
		<thead>
			<tr>
				<th>StudentId</th>
				<th>StudentName</th>
				<th>StudentEmail</th>
				<th>StudentBranch</th>
				<th>StudentSection</th>
				<th>StudentMobileNo</th>
				<th>Gender</th>
				<th>Action</th>
			</tr>
		</thead>
		</tbody>
		<%
		    studentdao dao = new studentdao(studentconnections.getConnection());
		    List<student> Li = dao.getAllStudents();
		for(student s: Li)
		{    
		%>
		<tr>
			<td><%= s.getStudentId() %></td>
			<td><%= s.getStudentName() %></td>
			<td><%= s.getStudentEmail() %>></td>
			<td><%= s.getStudentBranch() %>></td>
			<td><%= s.getStudentSection() %>></td>
			<td><%= s.getStudentMobileNo() %>></td>
			<td><%= s.isGender() %>></td>
			<td>
				<Button>Edit</Button>
				<button><a  href="Delete? StudentId=<%=s.getStudentId() %>"> Delete></a></button>r
			</td>
		</tr>
		<%
		}
		%>
		</tbody>
	</table>
	</body>
</html>