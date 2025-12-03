package org.tech.Service;

import java.util.List;

import org.tech.Module.Event;
import org.tech.Repository.EventRepository;
import org.tech.Repository.EventRepositoryImpl;

public class EventServiceImpl implements EventService{
	EventRepository rep=new EventRepositoryImpl();
	@Override
	public boolean addEventDetails(Event e) {
		// TODO Auto-generated method stub
		return rep.addEventDetails(e);
	}
	@Override
	public List<Event> getAllEventDetails() {
		// TODO Auto-generated method stub
		return rep.getAllEventDetails();
	}
	@Override
	public List<Event> getAll_Upcoming_EventDetails() {
		// TODO Auto-generated method stub
		return rep.getAll_Upcoming_EventDetails();
	}
	@Override
	public boolean deleteEventBy_EventId(int eid) {
		// TODO Auto-generated method stub
		return rep.deleteEventBy_EventId(eid);
	}
	@Override
	public boolean updateEventDetailsBy_EventName(String ename, String evenue, int ecapacity) {
		// TODO Auto-generated method stub
		return rep.updateEventDetailsBy_EventName(ename, evenue, ecapacity);
	}

}
