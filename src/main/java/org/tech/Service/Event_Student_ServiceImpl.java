package org.tech.Service;

import org.tech.Module.Student;
import org.tech.Repository.Event_Student_Repo;
import org.tech.Repository.Event_Student_RepoImpl;

public class Event_Student_ServiceImpl implements Event_Student_Service{
	
	Event_Student_Repo esRepo=new Event_Student_RepoImpl();
//	@Override
//	public boolean isRegisterStudentForEvent(Student s) {
//		// TODO Auto-generated method stub
//		return esRepo.isRegisterStudentForEvent(s);
//	}
	
}
