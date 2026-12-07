package com.wms;

public class CreateAccount {
	private int Id;
	private String name;
	private long phone;
	private String date;
	private int salary;
	private double height;
	
	
	public CreateAccount(int id, String name, long phone, String date, int salary, double height) {
		super();
		Id = id;
		this.name = name;
		this.phone = phone;
		this.date = date;
		this.salary = salary;
		this.height = height;
	}
	
	
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public double getHeight() {
		return height;
	}
	public void setHeight(double height) {
		this.height = height;
	}
	@Override
	public String toString() {
		return "Id =" + Id + "\n[ name=" + name + ", phone=" + phone + ", date=" + date + ", salary="
				+ salary + ", height=" + height + "]";
	}
	
}
