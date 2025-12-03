package org.tech.Service;

import java.util.List;

import org.tech.Module.Event;
import org.tech.Module.Student;

public interface StudentService {

	boolean validateUser(String uname, String password);

	boolean addStudentDetails(Student s);

	List<Student> getAllStudentsDetails();

	boolean updateStudentDetailsById(String email, int sid);

	boolean deleteStudentDetailsById(int sid);

	List<Student> searchStudentDetailsBy_DeptName(String deptName);

	List<Student> searchStudentsDetailBy_Email(String gmail);
	
}
