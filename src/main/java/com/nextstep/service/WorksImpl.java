package com.nextstep.service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.nextstep.DbConn.Conn;
import com.nextstep.model.Emodel;


public class WorksImpl implements Works {

	PreparedStatement p = null ;
	
	@Override
	public void insert(Emodel model) throws Exception {
		// TODO Auto-generated method stub
		String sql = "INSERT INTO employee(name,contact,salary,filepath) VALUES (?, ?, ?,?)";
	    p= Conn.getConnection().prepareStatement(sql);
	    p.setString(1, model.getName());
		p.setInt(2, model.getContact());
		p.setInt(3, model.getSalary());
		p.setString(4, model.getFile_path());
		
	   p.executeUpdate();
	}

	@Override
	public List<Emodel> getDetails() throws Exception {
		// TODO Auto-generated method stub
		List<Emodel> list = new ArrayList<Emodel>();
		String sql ="select * from employee ";
		p = Conn.getConnection().prepareStatement(sql);
		ResultSet rs = p.executeQuery();
		
		while(rs.next()) {
			Emodel model = new Emodel();
			model.setId(rs.getInt("id"));
			model.setName(rs.getString("name"));
			model.setContact(rs.getInt("contact"));
			model.setSalary(rs.getInt("salary"));
			model.setFile_path(rs.getString("filepath"));
			list.add(model);
		}
		return list;
	}

	@Override
	public void delete(int id) throws Exception {
		// TODO Auto-generated method stub
		String sql="delete from employee where id=?";
		p = Conn.getConnection().prepareStatement(sql);
		p.setInt(1, id);
		p.executeUpdate();
	}
	
	
	@Override
	public Emodel getUserById(int id)  {
		// TODO Auto-generated method stub
		Emodel model = new Emodel();

		try {
		String sql ="select * from employee where id = ? ";
		p = Conn.getConnection().prepareStatement(sql);
		p.setInt(1, id);
		ResultSet rs = p.executeQuery();
		while(rs.next()) {
			model.setId(rs.getInt("id"));
			model.setName(rs.getString("name"));
			model.setContact(rs.getInt("contact"));
			model.setSalary(rs.getInt("salary"));
			model.setFile_path(rs.getString("filepath"));
		}
		}catch(Exception e) {
			System.out.println(e);
		}
		return model;
	}
	
	
	
	@Override
	public void update(int id, Emodel model) {
		// TODO Auto-generated method stub
		String sql ="update employee set name=?,contact=?,salary=?,filepath=? where id=?";
		try {
			p = Conn.getConnection().prepareStatement(sql);
			 p.setString(1, model.getName());
			 p.setInt(2, model.getContact());
			 p.setInt(3, model.getSalary());
			 p.setString(4, model.getFile_path());
			 p.setInt(5, id);
			 p.executeUpdate();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public List<Emodel> search(String name)  throws Exception {
		// TODO Auto-generated method stub
	
		List<Emodel> list = new ArrayList<Emodel>();
		
		String sql ="select * from employee where name like ?";
		p = Conn.getConnection().prepareStatement(sql);
        p.setString(1, "%"+name+"%"); 

		ResultSet rs = p.executeQuery();
		
		while(rs.next()) {
			Emodel model = new Emodel();
			model.setId(rs.getInt("id"));
			model.setName(rs.getString("name"));
			model.setContact(rs.getInt("contact"));
			model.setSalary(rs.getInt("salary"));
			model.setFile_path(rs.getString("filepath"));
			list.add(model);
		}
		

		return list;
		
 }

}
