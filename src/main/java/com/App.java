package com;
import java.util.Scanner;
import com.service.EmployeeService;
public class App 
{
	 
    public static void main(String[] args)
    {
    	EmployeeService employeeService = new EmployeeService();
//    	do {
     	System.out.println("Enter \n 1 for Employee Registration "
     			+ "\n 2  selecting Employee Details By using ID "
     			+ "\n 3 for upadate Employee Mobile Number BY USING ID "
     			+ "\n 4 Delete Employeee Details By using ID"
     			+"\n 5.To Update Employee salary By Using Employee Department Number"
     			+ "\n 6.To Delete Employee Details BY using Email ID"
     			+"\n  7. To Update Employee Mobile Number By Using Email ID"
     			+"\n  8. TO select Employee Details By Using Mobile Number"
     			+ "\n 9.TO select Employee Details By Using Department number");
     	
     	 Scanner sc = new Scanner(System.in);
    	 int choice = sc.nextInt();
    	
    	
    	switch (choice) 
    	{
		case 1:
       	employeeService.employeeRegistration();
			break;
			
		case 2:
			employeeService.selectByUsingID();
			break;
			
		case 3:
			employeeService.UpdateEmployeeMobileNumberByUsingEmployeeID();
			break;
			
		case 4:
			employeeService.deleteEmployeeDetailsByUsingEmployeeID();
			break;
			
		case 5:
			employeeService.UpdateEmployeeSalaryByUsingDepartmentNumber();
			break;
			
		case 6:
			employeeService.ToDeleteEmployeeDetailsBasedOnEmailID();
			break;
			
		case 7:
			employeeService.ToUpdateEmployeeMobileNumberByUsingEmailID();
			break;
			
		case 8:
			employeeService.selectEmpDetailsByUsingMobileNum();
			break;
			
		case 9:
			employeeService.selectEmpDetailsUsingDeptno();
			break;
			
		default:
			System.out.println("Invalid Request...");
			break;
		}	
//    	System.out.println("DO you want to continue 😊😊😊😊 Enter \n yes \n No");
//    	String ch = sc.next();
//    	if(ch.equalsIgnoreCase("NO"))
//    	{
//    		System.out.println("-----------Thank you----------------");
//    	}
//    	}while(true);
}
}
   
