package org.tech.Repository;

import java.util.List;

import org.tech.Module.Event;
import org.tech.Module.Student;

public interface Event_Student_Repo {

	boolean registerStudentForEvent(Event event, Student s);

	List<Student> getAllStudentsEventWise();

	
}
