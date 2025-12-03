package org.tech.Repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import org.tech.Module.Event;
import java.util.*;
import DBConfig.DBInitialize;

public class EventRepositoryImpl implements EventRepository{

	
	@Override
	public boolean addEventDetails(Event e) {
		// TODO Auto-generated method stub
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		try {
			
			stmt =conn.prepareStatement("insert into event values('0',?,?,?,?)");
			stmt.setString(1, e.getName());
			stmt.setDate(2, java.sql.Date.valueOf(e.getEventDate()));
			stmt.setString(3, e.getVenue());
			stmt.setInt(4, e.getCapacity());
			int value=stmt.executeUpdate();
			return value>0?true:false;
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Event> getAllEventDetails() {
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		List<Event> list=new ArrayList<>();
		// TODO Auto-generated method stub
		try {
			stmt=conn.prepareStatement("select *from event");
			rs=stmt.executeQuery();
			while(rs.next()) {
				Event e=new Event();
				e.setEvent_Id(rs.getInt(1));
				e.setName(rs.getString(2));
				e.setEventDate(rs.getDate(3).toLocalDate());
				e.setVenue(rs.getString(4));
				e.setCapacity(rs.getInt(5));
				
				list.add(e);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return list;
	}

	@Override
	public List<Event> getAll_Upcoming_EventDetails() {
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		List<Event> list=new ArrayList<>();
		// TODO Auto-generated method stub
		try {
			stmt=conn.prepareStatement("select *from event where edate> curdate()");
			rs=stmt.executeQuery();
			while(rs.next()) {
				Event e=new Event();
				e.setEvent_Id(rs.getInt(1));
				e.setName(rs.getString(2));
				e.setEventDate(rs.getDate(3).toLocalDate());
				e.setVenue(rs.getString(4));
				e.setCapacity(rs.getInt(5));
				
				list.add(e);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
	@Override
	public boolean deleteEventBy_EventId(int eid) {
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		// TODO Auto-generated method stub
		try {
			stmt=conn.prepareStatement("delete from event where eid=?");
			stmt.setInt(1, eid);
			int value=stmt.executeUpdate();
			return value>0?true:false;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean updateEventDetailsBy_EventName(String ename, String evenue, int ecapacity) {
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		try {
			stmt=conn.prepareStatement("update event set venue=?, capacity=? where ename=?");
			stmt.setString(1, evenue);
			stmt.setInt(2, ecapacity);
			stmt.setString(3, ename);
			int value=stmt.executeUpdate();
			return value>0?true:false;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
}
