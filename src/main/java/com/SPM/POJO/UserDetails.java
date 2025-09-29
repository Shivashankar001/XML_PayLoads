package com.SPM.POJO;

public class UserDetails {
	
	private String name;
	private String mobileNumber;
	private int age;
	private String city;
	private String gender;
	private String qualification;
	private String country;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public UserDetails(String name, String mobileNumber, int age, String city, String gender, String qualification,
			String country) {
		super();
		this.name = name;
		this.mobileNumber = mobileNumber;
		this.age = age;
		this.city = city;
		this.gender = gender;
		this.qualification = qualification;
		this.country = country;
	}
	public UserDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "UserDetails [name=" + name + ", mobileNumber=" + mobileNumber + ", age=" + age + ", city=" + city
				+ ", gender=" + gender + ", qualification=" + qualification + ", country=" + country + "]";
	}	
	

}
