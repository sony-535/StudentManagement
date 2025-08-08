package model;

public class student {
	private long StudentId;
    private String StudentName;
    private String StudentEmail;
    private String StudentBranch;
    private String StudentSection;
    private long StudentMobileNo;
    private boolean Gender;
	public long getStudentId() {
		return StudentId;
	}
	public void setStudentId(long studentId) {
		StudentId = studentId;
	}
	public String getStudentName() {
		return StudentName;
	}
	public void setStudentName(String studentName) {
		StudentName = studentName;
	}
	public String getStudentEmail() {
		return StudentEmail;
	}
	public void setStudentEmail(String studentEmail) {
		StudentEmail = studentEmail;
	}
	public String getStudentBranch() {
		return StudentBranch;
	}
	public void setStudentBranch(String studentBranch) {
		StudentBranch = studentBranch;
	}
	public String getStudentSection() {
		return StudentSection;
	}
	public void setStudentSection(String studentSection) {
		StudentSection = studentSection;
	}
	public long getStudentMobileNo() {
		return StudentMobileNo;
	}
	public void setStudentMobileNo(long studentMobileNo) {
		StudentMobileNo = studentMobileNo;
	}
	public boolean isGender() {
		return Gender;
	}
	public void setGender(boolean gender) {
		Gender = gender;
	}
	public student(long studentId, String studentName, String studentEmail, String studentBranch, String studentSection,
			long studentMobileNo, boolean gender) {
		super();
		StudentId = studentId;
		StudentName = studentName;
		StudentEmail = studentEmail;
		StudentBranch = studentBranch;
		StudentSection = studentSection;
		StudentMobileNo = studentMobileNo;
		Gender = gender;
	}
	public student() {
		super();
		// TODO Auto-generated constructor stub
	}

}
