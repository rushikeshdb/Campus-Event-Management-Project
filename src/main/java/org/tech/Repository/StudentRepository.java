package org.tech.Repository;

import java.util.List;

import org.tech.Module.Student;

public interface StudentRepository {

	boolean validateUser(String uname, String password);

	boolean addStudentDetails(Student s);

	List<Student> getAllStudentsDetails();

	boolean updateStudentDetailsById(String email, int sid);

	boolean deleteStudentDetailsById(int sid);

	List<Student> searchStudentDetailsBy_DeptName(String deptName);

	List<Student> searchStudentDetailsBy_Email(String gmail);

}
