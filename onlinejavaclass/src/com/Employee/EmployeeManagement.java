package com.Employee;

public class EmployeeManagement {
	private int employeeId;
	private String name;
	private String department;
	private double salary;
	public EmployeeManagement() {}
	public EmployeeManagement(int employeeId, String name, String department, double salary) {
		
		this.employeeId = employeeId;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}
	public EmployeeManagement(int employeeId, String name) {
		
		this.employeeId = employeeId;
		this.name = name;
		
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public double calculateAnnualSalary() {
		return 12*this.salary;
	}
	@Override
	public String toString() {
		return "EmployeeManagement [employeeId=" + employeeId + ", name=" + name + ", department=" + department
				+ ", salary=" + salary + "]";
	}
	
	

}
