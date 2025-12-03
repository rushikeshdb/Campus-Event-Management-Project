package org.tech.Service;

import java.util.List;

import org.tech.Module.Student;
import org.tech.Repository.StudentRepository;
import org.tech.Repository.StudentRepositoryImpl;

public class StudentServiceImpl implements StudentService{

	StudentRepository erep=new StudentRepositoryImpl();
	@Override
	public boolean validateUser(String uname, String password) {
		// TODO Auto-generated method stub
		return erep.validateUser(uname, password);
	}
	@Override
	public boolean addStudentDetails(Student s) {
		// TODO Auto-generated method stub
		return erep.addStudentDetails(s);
	}
	@Override
	public List<Student> getAllStudentsDetails() {
		// TODO Auto-generated method stub
		return erep.getAllStudentsDetails();
	}
	@Override
	public boolean updateStudentDetailsById(String email, int sid) {
		// TODO Auto-generated method stub
		return erep.updateStudentDetailsById(email, sid);
	}
	@Override
	public boolean deleteStudentDetailsById(int sid) {
		// TODO Auto-generated method stub
		return erep.deleteStudentDetailsById(sid);
	}
	@Override
	public List<Student> searchStudentDetailsBy_DeptName(String deptName) {
		// TODO Auto-generated method stub
		return erep.searchStudentDetailsBy_DeptName(deptName);
	}
	@Override
	public List<Student> searchStudentsDetailBy_Email(String gmail) {
		// TODO Auto-generated method stub
		return erep.searchStudentDetailsBy_Email(gmail);
	}
}
