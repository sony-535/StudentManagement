package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import dao.studentdao;
import dbconnections.studentconnections;
import model.student;

@WebServlet("/StudentRegistration")
public class studentinsertion extends HttpServlet {  
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		Long StudentId = Long.parseLong(req.getParameter("StudentId"));
		String StudentName = req.getParameter("StudentName");
		String StudentEmail = req.getParameter("StudentEmail");
		String StudentBranch = req.getParameter("StudentBranch");
		String StudentSection = req.getParameter("StudentSection");
		Long StudentMobileNo = Long.parseLong(req.getParameter("StudentMobileNo"));
		Boolean gender = Boolean.parseBoolean(req.getParameter("Gender"));
		student s = new student(StudentId,StudentName,StudentEmail,StudentBranch,StudentSection,StudentMobileNo,gender);
		studentdao dao = new studentdao(studentconnections.getConnection());
		 boolean f = dao.addstudent(s);
		 if(f) {
			 resp.sendRedirect("StudentDashboard.jsp");
		 }
		 else {
			 resp.sendRedirect("StudentRegistration.jsp");
		 }
	}
 
}