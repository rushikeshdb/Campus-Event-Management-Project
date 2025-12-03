package org.tech.Repository;

import java.util.List;

import org.tech.Module.Event;

public interface EventRepository {

	boolean addEventDetails(Event e);

	List<Event> getAllEventDetails();

	List<Event> getAll_Upcoming_EventDetails();

	boolean deleteEventBy_EventId(int eid);

	boolean updateEventDetailsBy_EventName(String ename, String evenue, int ecapacity);

}
