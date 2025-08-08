package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.studentdao;
import dbconnections.studentconnections;
@WebServlet("/Delete")
public class studentdelete extends HttpServlet{ @Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	long StudentId = Long.parseLong(req.getParameter("StudentId"));
	studentdao dao = new studentdao(studentconnections.getConnection());
	boolean f = dao.deletestudent(StudentId);
	if(f) {
		resp.sendRedirect("Userdashborad.jsp");
	}
	else {
		resp.sendRedirect("Userdashborad.jsp");
	}
	
	
}

}
