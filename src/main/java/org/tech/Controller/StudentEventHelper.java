package org.tech.Controller;
import java.time.LocalDate;
import java.util.*;

import org.tech.Module.Event;
import org.tech.Module.Student;
import org.tech.Repository.Event_Student_Repo;
import org.tech.Repository.Event_Student_RepoImpl;
import org.tech.Service.AdminServiceHelperImpl;
public class StudentEventHelper {
	public static void startStudentWorking(Student s) {
		Event_Student_Repo esRepo=new Event_Student_RepoImpl();
		Scanner sc=new Scanner(System.in);
		int choice;
		do {
			System.out.println("1. Register Student for Event Select Event And Fill Student Info");
			System.out.println("2. View Registrations Event-wise");
			System.out.println("3. View Registrations Student-wise: All events attended by a specific student");
			System.out.println("4. Check Event Capacity: (Registered count < capacity)");
			System.out.println("5. Cancel Registration: Delete using registration ID");
			System.out.println("6. Update Registration: Change student or event");
			System.out.println("7. Download Registration Report PDF: Event-wise or student-wise registration PDF");
			System.out.println();
			System.out.println("Please Enter the Choice :");
			choice=sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:
				List<Event> list=AdminServiceHelperImpl.esHelper.getAll_Upcoming_EventDetails();
				System.out.println();
	
				for(Event event:list) {
					System.out.println(event.getEvent_Id()+" "+event.getName()+" "+event.getEventDate()+" "+event.getVenue()+" "+event.getCapacity());
				}
				System.out.println();
				System.out.println("Please enter Event Name, Date");
				String eventName=sc.nextLine();
				System.out.println("Enter Event Date (yyyy-mm-dd):");
				String dateStr = sc.nextLine();    
				LocalDate date = LocalDate.parse(dateStr); 
				boolean flag=false;
				for(Event event:list) {
					if(event.getName().equals(eventName) && event.getEventDate().equals(date)) {
						flag=true;
						if(event.getCapacity()<=0) {
							System.out.println("Event Tickes Are Sold Out");
						}
						else {
							boolean b=esRepo.registerStudentForEvent(event,s);
							if(b) {
								System.out.println("Event Registration Successful...");
							}
							else {
								System.out.println("Event Registration Failed...");
							}
						}
						break;
					}
				}
				if(!flag) {
					System.out.println("Please enter Valid Event Details");
				}
				break;
			case 2:
				list=AdminServiceHelperImpl.esHelper.getAll_Upcoming_EventDetails();
				System.out.println();
				System.out.println("Here are All Events Are \n");
			
				for(Event event:list) {
					System.out.println(event.getEvent_Id()+" "+event.getName()+" "+event.getEventDate()+" "+event.getVenue()+" "+event.getCapacity());
				}
				System.out.println("Please enter event Name and Date");
		
				eventName=sc.nextLine();
				System.out.println("Enter Event Date (yyyy-mm-dd):");
				dateStr = sc.nextLine();    
				date = LocalDate.parse(dateStr); 
				for(Event event:list) {
					if(event.getName().equals(eventName) && event.getEventDate().equals(date)) {
						System.out.println("Event Details :");
						System.out.println(event.getName()+" "+event.getEventDate()+" "+event.getVenue()+" "+event.getCapacity()+"\n");
						
						List<Student> stdList=esRepo.getAllStudentsEventWise();
						for(Student student:stdList) {
							System.out.println(student.getName()+" "+student.getEmail()+" "+student.getContact()+" "+student.getDepartment());
						}
						System.out.println();
						break;
					}
				}
				
				break;
			}
		}while(choice<=10);
	}

}
