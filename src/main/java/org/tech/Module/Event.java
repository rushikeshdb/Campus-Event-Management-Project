package org.tech.Module;
import java.sql.Date;
import java.time.LocalDate;
public class Event {
	private int Event_Id;
	private String name;
	private LocalDate eventDate;
	private String venue;
	private int capacity;
	
	public int getEvent_Id() {
		return Event_Id;
	}
	public void setEvent_Id(int event_Id) {
		Event_Id = event_Id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getEventDate() {
		return eventDate;
	}
	public void setEventDate(LocalDate eventDate) {
		this.eventDate = eventDate;
	}
	public String getVenue() {
		return venue;
	}
	public void setVenue(String venue) {
		this.venue = venue;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
}
