package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.student;

public class studentdao {
	private Connection conn;
	public studentdao(Connection conn) {
		super();
		this.conn = conn;
	}
	public boolean addstudent(student s) {
		boolean f=false;
		try {
			String sql="insert into student(StudentId,StudentName,StudentEmail,StudentBranch,StudentSection,StudentMobileNo,Gender) values(?,?,?,?,?,?,?)";
			PreparedStatement pmst = conn.prepareStatement(sql);
			pmst.setLong(1, s.getStudentId());
			pmst.setString(2, s.getStudentName());
			pmst.setString(3,s.getStudentEmail());
			pmst.setString(4,s.getStudentBranch());
			pmst.setString(5, s.getStudentSection());
			pmst.setLong(6, s.getStudentMobileNo());
			pmst.setBoolean(7, s.isGender());
			int i=pmst.executeUpdate();
			if(i==1) {
				f=true;
			}
			pmst.close();
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return f;
		
	}
	public List<student> getAllStudents() {
		List<student> li = new ArrayList<student>();
		student s = null;
		try {
			String sql = "select * from student";
			PreparedStatement pmst = conn.prepareStatement(sql);
			ResultSet rs = pmst.executeQuery();
			while (rs.next()) {
				s = new student();
				s.setStudentId(rs.getLong("studentId"));
				s.setStudentName(rs.getString("studentName"));
				s.setStudentEmail(rs.getString("studentEmail"));
				s.setStudentBranch(rs.getString("studentBranch"));
				s.setStudentSection(rs.getString("studentSection"));
				s.setStudentMobileNo(rs.getLong("studentMobileNo"));
				s.setGender(rs.getBoolean("Gender"));
				li.add(s);

			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return li;
	}
	public student getBystudentId(long studentId) {
		student s = null;
		try {
			String sql = "select * from student where studentrollnumber=?";
			PreparedStatement pmst = conn.prepareStatement(sql);
			pmst.setLong(1, studentId);
			ResultSet rs = pmst.executeQuery();
			while (rs.next()) {
				s = new student();
				s.setStudentId(rs.getLong("studentId"));
				s.setStudentName(rs.getString("studentName"));
				s.setStudentEmail(rs.getString("studentEmail"));
				s.setStudentBranch(rs.getString("studentBranch"));
				s.setStudentSection(rs.getString("studentSection"));
				s.setStudentMobileNo(rs.getLong("studentMobileNo"));
				s.setGender(rs.getBoolean("Gender"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return s;

	}
	public boolean deletestudent(long StudentId )
	{
		boolean f=false;
		try {	String sql="delete from Student where StudentId=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setLong(1,StudentId);
			
			int i=pmst.executeUpdate();
			if(i==1)
			{
				f = true;
				}
			pmst.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return f;
	}
	public boolean updatestudent(student s) {
		boolean f=false;  
		try {
			
			String sql="update student set studentId=?, studentName=?,studentEmail=?,studentBranch=?,studentSection=?,studentmobilenumber=?,gender=? where studentrollnumber=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setLong(1, s.getStudentId());
			pmst.setString(2, s.getStudentName());
			pmst.setString(3,s.getStudentEmail());
			pmst.setString(4,s.getStudentBranch());
			pmst.setString(5, s.getStudentSection());
			pmst.setLong(6, s.getStudentMobileNo());
			pmst.setBoolean(7, s.isGender());
			int i=pmst.executeUpdate();
			if(i==1) {
				f=true;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		return f;
		
	}

}