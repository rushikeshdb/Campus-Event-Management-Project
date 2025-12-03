package org.tech.Controller;

import java.util.*;

import org.tech.Module.Student;
import org.tech.Repository.StudentRepository;
import org.tech.Repository.StudentRepositoryImpl;
import org.tech.Service.StudentService;
import org.tech.Service.StudentServiceImpl;

public class CampusEventController {
	public static void main(String[] args) {
		StudentRepository srep=new StudentRepositoryImpl();
		StudentService es=new StudentServiceImpl();
		Scanner sc=new Scanner(System.in);
		int choice;
		
		do {
			System.out.println("1.Login");
			System.out.println();
			System.out.println("Please enter the choice");
			choice=sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1: 
				System.out.println("Please enter Username and password");
				String uname=sc.nextLine();
				String password=sc.nextLine();
				if(uname.equals("useradmin") && password.equals("admin")){
					System.out.println("Admin Login Successful...");
					AdminEventHelper.WorkingPannel();
				}
				else {
					List<Student> list=srep.getAllStudentsDetails();
					boolean flag=false;
					for(Student s:list) {
						if(s.getEmail().equals(uname) && s.getContact().equals(password)) {
							System.out.println("Student Login Successful");
							flag=true;
							StudentEventHelper.startStudentWorking(s);
							break;
						}
					}
					if(!flag) {
						System.out.println("Invalid Credentials");
					}
				}
				break;
			case 2:
				break;
			case 3:
				break;
			default:System.out.println("Please enter the valid Choice");
			}
		}while(choice<=5);
	}
}
