package com.codegnan.javaapp12032026.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.codegnan.javaapp12032026.entity.Person;

public class PersonDao {
	public void insertPersons(Person person) {
		Dao.loadDriverClass();
		Connection connection = Dao.createConnection();
		Statement statement = Dao.createStatement(connection);
		
		String sql = "INSERT INTO person VALUES(";
		sql += person.getPersonId();
		sql += ", '" + person.getFirstName() + "'";
		sql += ", '" + person.getMiddleName() + "'";
		sql += ", '" + person.getLastName() + "'";
		sql += ", '" + person.getGender() + "'";
		sql += ", '" + person.getDateOfBirth() + "')";
		sql += ", '" + person.getCityOfBirth() + "')";
		sql += ", '" + person.getStateOfBirth() + "')";
		sql += ", '" + person.getFatherName() + "')";
		sql += ", '" + person.getMotherName() + "')";
		sql += ", '" + person.getHusbandOrSpouseName() + "')";
			
		int noOfRowsAffected = Dao.executeDml(statement, sql);
		if(noOfRowsAffected != 0) {
			System.out.println("Record Successfully Saved.");
		}
		
		Dao.closeStatement(statement);
		Dao.closeConnection(connection);
	}
	
	public void selectAllPersons() {
		Dao.loadDriverClass();
		Connection connection = Dao.createConnection();
		Statement statement = Dao.createStatement(connection);
		
		String sql = "SELECT * FROM person";
			
		ResultSet resultSet = Dao.createResultSet(statement, sql);
		try {
			while(resultSet.next()) {
				Person person = new Person();
				person.setPersonId(resultSet.getInt("person_id"));
				person.setFirstName(resultSet.getString("first_name"));
				person.setMiddleName(resultSet.getString("middle_name"));
				person.setLastName(resultSet.getString("last_name"));
				person.setGender(resultSet.getString("gender"));
				person.setDateOfBirth(resultSet.getString("date_of_birth"));
				person.setCityOfBirth(resultSet.getString("city_of_birth"));
				person.setStateOfBirth(resultSet.getString("state_of_birth"));
				person.setFatherName(resultSet.getString("father_name"));
				person.setMotherName(resultSet.getString("mother_name"));
				person.setHusbandOrSpouseName(resultSet.getString("husband_spouse_name"));
				
				System.out.println(person);
				System.out.println();
			}
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		Dao.closeStatement(statement);
		Dao.closeConnection(connection);
	}
}


