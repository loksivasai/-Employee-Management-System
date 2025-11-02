package com.service;

import java.util.Scanner;
import com.dao.EmployeeDAO;
import com.entity.EmployeeDetails;

public class EmployeeService
{
    static Scanner sc = new Scanner(System.in);
    EmployeeDAO employeeDAO = new EmployeeDAO();
	public  void employeeRegistration()
	{
		
		
		
		System.out.println("Enter Employee Name");
		String ename = sc.next();
		System.out.println("Enter Employee Email ID");
		String eemailid=sc.next();
		System.out.println("Enter  Employee Mobile Number");
		long emobilenumber=sc.nextLong();
		System.out.println("Enter Employee Salary");
		double esalary=sc.nextDouble();
		System.out.println("Enter Employee department number");
		int edeptno=sc.nextInt();
		
		
		//Insert the details in entity class object....
		EmployeeDetails employeeDetails = new EmployeeDetails();
		employeeDetails.setEmpname(ename);
		employeeDetails.setEmpemailid(eemailid);
		employeeDetails.setEmpmobilenumber(emobilenumber);
		employeeDetails.setEmpsalary(esalary);
		employeeDetails.setDeptno(edeptno);
		
		employeeDAO.insertionOperation(employeeDetails); 
	
	}
public void selectByUsingID()
{
	System.out.println("Enter Employee ID");
	int eid=sc.nextInt();
	employeeDAO.findEmployeeDetailsByUsingEmployeeID(eid);
}




	public void UpdateEmployeeMobileNumberByUsingEmployeeID()
	{
		System.out.println("Enter  Employee Mobile Number");
		long emobilenumber=sc.nextLong();
		System.out.println("Enter Employee ID");
		int empid =sc.nextInt();
		employeeDAO.UpdateEmployeeMobileNumberByUsingID(emobilenumber, empid);
	}
	
	
public void	deleteEmployeeDetailsByUsingEmployeeID()
{
	System.out.println("Enter Employee ID");
	int empid=sc.nextInt();
	employeeDAO.deleteEmployeeDetailsByUsingEmployeeeID(empid);
	
	
}
	
public void UpdateEmployeeSalaryByUsingDepartmentNumber()
{
	System.out.println("Enter Employeee Salary");
	double esalary=sc.nextDouble();
	System.out.println("Enter Employeee Department Number");
	int edeptno=sc.nextInt();
	employeeDAO.UpdateEmployeeSalaryByUsingDepartmentNumber(esalary, edeptno);
	
}

public void ToDeleteEmployeeDetailsBasedOnEmailID()
{
	System.out.println("Enter Employee Email ID");
	String emailid=sc.next();
	employeeDAO.ToDeleteEmployeeDetailsBasedOnEmailID();
}
	

public void  ToUpdateEmployeeMobileNumberByUsingEmailID()
{
	
	System.out.println("Enter employee MobileNumber");
	long emobilenumber =sc.nextLong();
	System.out.println("Enter employee Email ID");
	String eemailid=sc.next();
	employeeDAO.ToUpdateEmployeeMobileNumberByUsingEmailID(emobilenumber, eemailid);
	
}



public void selectEmpDetailsByUsingMobileNum()
{
	   System.out.println("Enter the mobile number");
	   long mobileNum=sc.nextLong();
	   employeeDAO.selectEmpDeatilsByUsingMobileNum(mobileNum);
}

public void selectEmpDetailsUsingDeptno() 
{
    System.out.println("Enter the department number: ");
    int deptno = sc.nextInt();
    employeeDAO.selectEmployeeDetailsUsingDeptno(deptno);
}


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
