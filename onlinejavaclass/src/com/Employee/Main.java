package com.Employee;

public class Main {
	public static void main(String[] args) {
		EmployeeManagement emp1=new EmployeeManagement(4,"SUPRITI","B.TECH",60000.00);
		EmployeeManagement emp2=new EmployeeManagement(3,"SUBHRA","HR", 45000.00);
		EmployeeManagement emp3=new EmployeeManagement(3,"SUBH0");
		emp3.setSalary(500000);
		emp3.setDepartment("General Manager");
		emp1.setSalary(70000.00);
		System.out.println("Annual salary of Subhra=  " +  emp2.calculateAnnualSalary());
		System.out.println("Annual salary of Supriti=" +  emp3.calculateAnnualSalary());
		System.out.println("The Dept. of SUPRITI= " +  emp3.getDepartment()    );
		System.out.println("The NAME OF EMP3= " +  emp3.getName()   );
	}

	}


