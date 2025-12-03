package org.tech.Controller;
import java.time.LocalDate;
import java.util.*;
import org.tech.Module.Event;
import org.tech.Module.Student;
import org.tech.Service.AdminServiceHelperImpl;
import org.tech.Service.EventService;
import org.tech.Service.EventServiceImpl;

public class AdminEventHelper {
	
	//private static Object asHelper;

	public static void WorkingPannel() {
		Scanner sc=new Scanner(System.in);
		int choice;
		do {
			System.out.println();
			System.out.println("1. Add New Event");
			System.out.println("2. View All Event");
			System.out.println("3. View Upcoming Events where data > today");
			System.out.println("4. Delete Event Using event Id");
			System.out.println("5. Update Event Details by Event Name");
			System.out.println("6. Download Event Report PDF Export All Events or upcoming events");
			System.out.println("7. Add Student");
			System.out.println("8. Show All Student");
			System.out.println("9. Update Student Details By StudentId");
			System.out.println("10. Delete Student Details By Id");
			System.out.println("11. Search Student By Department Name");
			System.out.println("12. Search Student By Email");
			System.out.println("18. LogOut");
			System.out.println();
			System.out.println("Please enter the Admin Choice");
			choice=sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:
				System.out.println("Please enter Event Name, Date, Venue, Capacity");
				String ename=sc.nextLine();
				System.out.println("Enter Event Date (yyyy-mm-dd):");
				String dateStr = sc.nextLine();    
				LocalDate date = LocalDate.parse(dateStr);  
				String venue=sc.nextLine();
				int capacity=sc.nextInt();
				
				Event e=new Event();
				e.setName(ename);
				e.setVenue(venue);
				e.setEventDate(date);
				e.setCapacity(capacity);
				
				boolean status=AdminServiceHelperImpl.esHelper.addEventDetails(e);
				if(status) {
					System.out.println("Event Added Successfully");
				}
				else {
					System.out.println("Event Not Added");
				}
				break;
			case 2:
				List<Event> Event_list=AdminServiceHelperImpl.esHelper.getAllEventDetails();
				if(Event_list!=null) {
					for(Event li:Event_list) {
						System.out.println(li.getEvent_Id()+" "+li.getName()+" "+li.getEventDate()+" "+li.getVenue()+" "+li.getCapacity());
					}
				}
				else {
					System.out.println("No Data Present To Show");
				}
				break;
			case 3:
				Event_list=AdminServiceHelperImpl.esHelper.getAll_Upcoming_EventDetails();
				if(Event_list!=null) {
					for(Event li:Event_list) {
						System.out.println(li.getEvent_Id()+" "+li.getName()+" "+li.getEventDate()+" "+li.getVenue()+" "+li.getCapacity());
					}
				}
				else {
					System.out.println("No Data Present To Show");
				}
				break;
			case 4:
				System.out.println("Please Enter Id where Record to be deleted");
				int eid=sc.nextInt();
				status=AdminServiceHelperImpl.esHelper.deleteEventBy_EventId(eid);
				if(status) {
					System.out.println("Event Deleted Successfully...");
				}
				else {
					System.out.println("Event Not Deleted...");
				}
				break;
			case 5:
				System.out.println("Please enter the Event Name, Venue and Capacity");
				ename=sc.nextLine();
				String evenue=sc.nextLine();
				int ecapacity=sc.nextInt();
				status=AdminServiceHelperImpl.esHelper.updateEventDetailsBy_EventName(ename, evenue, ecapacity);
				if(status) {
					System.out.println("Event Details Updated Successfully...");
				}
				else {
					System.out.println("Event Details Not Updated...");
				}
				break;
			case 7:
				//Add Student
				System.out.println("Please Enter Student Name, Email, Contact_Number");
				String name=sc.nextLine();
				String gmail=sc.nextLine();
				String contact_num=sc.nextLine();
				
				Student s=new Student();
				s.setName(name);
				s.setEmail(gmail);
				s.setContact(contact_num);
				
				boolean b=AdminServiceHelperImpl.asHelper.addStudentDetails(s);
				if(b) {
					System.out.println("Student Added Successfully...");
				}
				else {
					System.out.println("Student Not Added...");
				}
				break;
			case 8: 
				List<Student> list=AdminServiceHelperImpl.asHelper.getAllStudentsDetails();
				for(Student li:list) {
					System.out.println(li.getSid()+" "+li.getName()+" "+li.getContact()+" "+li.getEmail()+" "+li.getDepartment());
				}
				break;
			case 9:
				System.out.println("Please enter Student email to Update By Id");
				String email=sc.nextLine();
				int sid=sc.nextInt();
				b=AdminServiceHelperImpl.asHelper.updateStudentDetailsById(email,sid);
				if(b) {
					System.out.println("Student Mail Id Updated Successfully");
				}
				else {
					System.out.println("Student Mail Id Not Updated");
				}
				break;
			case 10:
				System.out.println("Enter Student Id Where Data to be deleted");
				sid=sc.nextInt();
				b=AdminServiceHelperImpl.asHelper.deleteStudentDetailsById(sid);
				if(b) {
					System.out.println("Student Data Deleted Successfully");
				}
				else {
					System.out.println("Student Data Not Deleted");
				}
				break;
			case 11:
				System.out.println("Please enter Department Name");
				String deptName=sc.nextLine();
				list=AdminServiceHelperImpl.asHelper.searchStudentDetailsBy_DeptName(deptName);
				for(Student li:list) {
					System.out.println(li.getSid()+" "+li.getName()+" "+li.getContact()+" "+li.getEmail()+" "+li.getDepartment());
				}
				break;
			case 12:
				System.out.println("Please enter Email Id");
				gmail=sc.nextLine();
				list=AdminServiceHelperImpl.asHelper.searchStudentsDetailBy_Email(gmail);
				for(Student li:list) {
					System.out.println(li.getSid()+" "+li.getName()+" "+li.getContact()+" "+li.getEmail()+" "+li.getDepartment());
				}
				break;
			case 18:
				System.out.println("Logout Successfully");
				System.exit(0);
				break;
			default:System.out.println("Invalid Admin Choice...");
//			case 1://Add Event
			
//			case 2://Update Event
//				break;
//			case 3://Delete Event
//				break;
//			case 4:// View All Event
//				break;
				//Venue Management
//			case 5://Add Venue
//				break;
//			case 6://Update Capacity
//				break;
//			case 7://Delete Venue
//				break;
//			case 8://View All Venues
//				break;
//				//Reporting Management
//			case 9://List All participents of specific Evnet
//				break;
//			case 10://Number of participents per event
//				break;
			
			}
		}while(choice<=15);
	}
}
