package org.tech.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.tech.Module.Event;
import org.tech.Module.Student;

import DBConfig.DBInitialize;

public class Event_Student_RepoImpl implements Event_Student_Repo{
 
	@Override
	public boolean registerStudentForEvent(Event event, Student s) {
		// TODO Auto-generated method stub
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		try {
			stmt=conn.prepareStatement("insert into stdevregistration (sid,eid) values(?,?)");
			stmt.setInt(1, s.getSid());
			stmt.setInt(2, event.getEvent_Id());
			int value=stmt.executeUpdate();
			return value>0?true:false;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Student> getAllStudentsEventWise() {
		// TODO Auto-generated method stub
		List<Student> list=new ArrayList<>();
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		try {
			stmt=conn.prepareStatement("select s.name, s.email, s.contact, s.deptName from students s "
					+ "inner join stdevregistration ser on s.sid=ser.sid inner join event e on e.eid=ser.eid");
			rs=stmt.executeQuery();
			while(rs.next()) {
				Student s =new Student();
				s.setName(rs.getString(1));
				s.setEmail(rs.getString(2));
				s.setContact(rs.getString(3));
				s.setDepartment(rs.getString(4));
				
				list.add(s);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return list;
	}
}
