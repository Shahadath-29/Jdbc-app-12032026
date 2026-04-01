package com.codegnan.javaapp12032026.entity;

import java.util.Objects;

public class Person {
	private  int personId;
	private String firstName;
	private String middleName;
	private String lastName;
	private String gender;
	private String dateOfBirth;
	private String cityOfBirth;
	private String stateOfBirth;
	private String fatherName;
	private String motherName;
	private String husbandOrSpouseName;
	
	public Person() {
	
	}
	
	
	public Person(int personId, String firstName, String middleName, String lastName, String gender, String dateOfBirth,
			String cityOfBirth, String stateOfBirth, String fatherName, String motherName, String husbandOrSpouseName) {
		
		this.personId = personId;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.gender = gender;
		this.dateOfBirth = dateOfBirth;
		this.cityOfBirth = cityOfBirth;
		this.stateOfBirth = stateOfBirth;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.husbandOrSpouseName = husbandOrSpouseName;
	}


	public int getPersonId() {
		return personId;
	}


	public String getFirstName() {
		return firstName;
	}


	public String getMiddleName() {
		return middleName;
	}


	public String getLastName() {
		return lastName;
	}


	public String getGender() {
		return gender;
	}


	public String getDateOfBirth() {
		return dateOfBirth;
	}


	public String getCityOfBirth() {
		return cityOfBirth;
	}


	public String getStateOfBirth() {
		return stateOfBirth;
	}


	public String getFatherName() {
		return fatherName;
	}


	public String getMotherName() {
		return motherName;
	}


	public String getHusbandOrSpouseName() {
		return husbandOrSpouseName;
	}


	public void setPersonId(int personId) {
		this.personId = personId;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}


	public void setCityOfBirth(String cityOfBirth) {
		this.cityOfBirth = cityOfBirth;
	}


	public void setStateOfBirth(String stateOfBirth) {
		this.stateOfBirth = stateOfBirth;
	}


	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}


	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}


	public void setHusbandOrSpouseName(String husbandOrSpouseName) {
		this.husbandOrSpouseName = husbandOrSpouseName;
	}


	@Override
	public String toString() {
		return "Person [personId=" + personId + ", firstName=" + firstName + ", middleName=" + middleName
				+ ", lastName=" + lastName + ", gender=" + gender + ", dateOfBirth=" + dateOfBirth + ", cityOfBirth="
				+ cityOfBirth + ", stateOfBirth=" + stateOfBirth + ", fatherName=" + fatherName + ", motherName="
				+ motherName + ", husbandOrSpouseName=" + husbandOrSpouseName + "]";
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Person other = (Person) obj;
		return Objects.equals(cityOfBirth, other.cityOfBirth) && Objects.equals(dateOfBirth, other.dateOfBirth)
				&& Objects.equals(fatherName, other.fatherName) && Objects.equals(firstName, other.firstName)
				&& Objects.equals(gender, other.gender)
				&& Objects.equals(husbandOrSpouseName, other.husbandOrSpouseName)
				&& Objects.equals(lastName, other.lastName) && Objects.equals(middleName, other.middleName)
				&& Objects.equals(motherName, other.motherName) && personId == other.personId
				&& Objects.equals(stateOfBirth, other.stateOfBirth);
	}
	
	
	

}
