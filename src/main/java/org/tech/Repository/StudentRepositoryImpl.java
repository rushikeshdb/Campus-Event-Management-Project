package org.tech.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import org.tech.Module.Student;

import DBConfig.DBInitialize;

public class StudentRepositoryImpl implements StudentRepository{
		
	@Override
	public boolean validateUser(String uname, String password) {
		// TODO Auto-generated method stub
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		try {
			stmt=conn.prepareStatement("select *from adminlogin where username=? and password=?");
			stmt.setString(1, uname);
			stmt.setString(2, password);
			rs=stmt.executeQuery();
			if(rs.next()) {
				return true;
			}
			else {
				return false;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean addStudentDetails(Student s) {
		// TODO Auto-generated method stub
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		try {
			stmt=conn.prepareStatement("insert into students (name, email, contact) values(?,?,?)");

			stmt.setString(1, s.getName());
			stmt.setString(2, s.getEmail());
			stmt.setString(3, s.getContact());
			
			int value=stmt.executeUpdate();
			
			return value>0?true:false;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Student> getAllStudentsDetails() {
		// TODO Auto-generated method stub
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		List<Student> list=new ArrayList<>(); 
		try {
			stmt=conn.prepareStatement("select *from students");
			rs=stmt.executeQuery();
			while(rs.next()) {
				Student s=new Student();
				s.setSid(rs.getInt(1));
				s.setName(rs.getString(2));
				s.setEmail(rs.getString(3));
				s.setContact(rs.getString(4));
				list.add(s);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public boolean updateStudentDetailsById(String email, int sid) {
		// TODO Auto-generated method stub
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		try {
			stmt=conn.prepareStatement("update students set email=? where sid=?");
			stmt.setString(1, email);
			stmt.setInt(2, sid);
			int value=stmt.executeUpdate();
			return value>0?true:false;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return false;
	}

	@Override
	public boolean deleteStudentDetailsById(int sid) {
		// TODO Auto-generated method stub
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		try {
			stmt=conn.prepareStatement("delete from students where sid=?");
			stmt.setInt(1, sid);
			int value=stmt.executeUpdate();
			return value>0?true:false;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Student> searchStudentDetailsBy_DeptName(String deptName) {
		// TODO Auto-generated method stub
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		List<Student> list=new ArrayList<>(); 
		try {
			stmt=conn.prepareStatement("select *from students where deptName=?");
			stmt.setString(1, deptName);
			rs=stmt.executeQuery();
			while(rs.next()) {
				Student s=new Student();
				s.setSid(rs.getInt(1));
				s.setName(rs.getString(2));
				s.setEmail(rs.getString(3));
				s.setContact(rs.getString(4));
				s.setDepartment(rs.getString(5));
				
				list.add(s);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<Student> searchStudentDetailsBy_Email(String gmail) {
		// TODO Auto-generated method stub
		Connection conn = DBInitialize.getConnection();
		PreparedStatement stmt;
		ResultSet rs;
		List<Student> list=new ArrayList<>(); 
		try {
			stmt=conn.prepareStatement("select *from students where email=?");
			stmt.setString(1, gmail);
			rs=stmt.executeQuery();
			while(rs.next()) {
				Student s=new Student();
				s.setSid(rs.getInt(1));
				s.setName(rs.getString(2));
				s.setEmail(rs.getString(3));
				s.setContact(rs.getString(4));
				s.setDepartment(rs.getString(5));
				
				list.add(s);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	} 	
}
