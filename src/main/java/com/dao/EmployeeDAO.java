package com.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.entity.EmployeeDetails;

public class EmployeeDAO 
{
    public  void insertionOperation(EmployeeDetails employeeDetails) 
    {
    	/*1.Load the persistence.xml file*/
    	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Employee_Mangement_System_By_Using_Hibernet");
    	
    	
    	
    	/* 2.Establish the connection
    	 * 3.Create a platform*/
    	EntityManager entityManager= entityManagerFactory.createEntityManager();
    	
    
    			
    	/*4.Begin the transaction*/
    	EntityTransaction entityTransaction = entityManager.getTransaction();
    	entityTransaction.begin();
    	
    	
    	entityManager.persist(employeeDetails);
    	System.out.println("Employee Details Inserted Sucessfully...");
    	
    	
    	
    	/*5.Performing the Operation
    	 * Insertion*/
    	/*6.Commiting the transaction*/
    	entityTransaction.commit();
    	
    }
    public void findEmployeeDetailsByUsingEmployeeID(int empid)
    {
    	/*1.Load the persistence.xml file*/
    	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Employee_Mangement_System_By_Using_Hibernet");
    	
    	

    	/* 2.Establish the connection
    	 * 3.Create a platform*/
    	EntityManager entityManager= entityManagerFactory.createEntityManager();
    	
    	/*4.Begin the transaction*/
    	EntityTransaction entityTransaction = entityManager.getTransaction();
    	entityTransaction.begin();
    	
    	//Selection
    	 EmployeeDetails employeeDetails=entityManager.find(EmployeeDetails.class,empid);
    	
    	
    	 if (employeeDetails!=null)
    	 {
    		 System.out.println("Employeee Name:"+employeeDetails.getEmpname());
             System.out.println("Employeee EmailID:"+employeeDetails.getEmpemailid());			
		 } 
    	 else
    	 {
             System.out.println("NO Data Found");
		 }
    	
    }
    
    public void UpdateEmployeeMobileNumberByUsingID(long mobilenumber,int empid)
    {
    	
    	/*1.Load the persistence.xml file*/
    	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Employee_Mangement_System_By_Using_Hibernet");
    	
    
    	/* 2.Establish the connection
    	 * 3.Create a platform*/
    	EntityManager entityManager= entityManagerFactory.createEntityManager();
    	
    	/*4.Begin the transaction*/
    	EntityTransaction entityTransaction = entityManager.getTransaction();
    	entityTransaction.begin();
    	
    	
    	EmployeeDetails employeeDetails = entityManager.find(EmployeeDetails.class,empid);
    	
    	if(employeeDetails!=null)
    	{
    		//Update
    		employeeDetails.setEmpmobilenumber(mobilenumber);
    		entityManager.merge(employeeDetails);
    		System.out.println("Employee Mobile Number Updated");
    	}
    	else
    	{
    		System.out.println("No data Found");
    	}
    	entityTransaction.commit();
    }
   
    public void	deleteEmployeeDetailsByUsingEmployeeeID(int empid)
    {
    	/*1.Load the persistence.xml file*/
    	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Employee_Mangement_System_By_Using_Hibernet");
    	
    
    	/* 2.Establish the connection
    	 * 3.Create a platform*/
    	EntityManager entityManager= entityManagerFactory.createEntityManager();
    	
    	/*4.Begin the transaction*/
    	EntityTransaction entityTransaction = entityManager.getTransaction();
    	entityTransaction.begin();
    	
    	
    	EmployeeDetails employeeDetails = entityManager.find(EmployeeDetails.class,empid);
    	if (employeeDetails!=null)
    	{
    		//Deletion
    		entityManager.remove(employeeDetails);
    		System.out.println("Employee Details are Deleted");
			
		} 
    	else 
    	{
    		System.out.println("NO data found");

		}
    	entityTransaction.commit();
    }
    public void UpdateEmployeeSalaryByUsingDepartmentNumber(double salary, int deptno)
    {
    	String update = "update EmployeeDetails emp  set emp.empsalary=?1 where emp.deptno=?2 ";
    	
    	/*1.Load the persistence.xml file*/
    	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Employee_Mangement_System_By_Using_Hibernet");
    	
    
    	/* 2.Establish the connection
    	 * 3.Create a platform*/
    	EntityManager entityManager= entityManagerFactory.createEntityManager();
    	
    	/*4.Begin the transaction*/
    	EntityTransaction entityTransaction = entityManager.getTransaction();
    	entityTransaction.begin();
    	
    	//Converting JPQL into the sql language.
    	  Query query=entityManager.createQuery(update);
    	  
    	  //Dyanamic values
    	  query.setParameter(1, salary);
    	  query.setParameter(2, deptno);
          int result = query.executeUpdate();
          if(result!=0)
          {
        	  System.out.println("Salary updated");
          }
          else
          {
        	  System.out.println("No Data Found");
          }
    	entityTransaction.commit();
    	
    	
    }
    
    public void ToDeleteEmployeeDetailsBasedOnEmailID()
    {
    	String delete = "delete from  EmployeeDetails emp where emp.empemailid='loki@gmail.com'";
    	
    	/*1.Load the persistence.xml file*/
    	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Employee_Mangement_System_By_Using_Hibernet");
    	
    
    	/* 2.Establish the connection
    	 * 3.Create a platform*/
    	EntityManager entityManager= entityManagerFactory.createEntityManager();
    	
    	/*4.Begin the transaction*/
    	EntityTransaction entityTransaction = entityManager.getTransaction();
    	entityTransaction.begin();
    	Query query =entityManager.createQuery(delete);
    	 int result = query.executeUpdate();
         if(result!=0)
         {
       	  System.out.println("Employee Details are Deleted...");
         }
         else
         {
       	  System.out.println("No Data Found");
         }
   	entityTransaction.commit();
   	
    	
    	
    }
    public void ToUpdateEmployeeMobileNumberByUsingEmailID(long emobilenumber,String eemailid)
    {
      String updatee = "update EmployeeDetails emp  set  emp.empmobilenumber= :eemobilenumber where emp.empemailid= :eemailid ";
    	
    	/*1.Load the persistence.xml file*/
    	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Employee_Mangement_System_By_Using_Hibernet");
    	
    
    	/* 2.Establish the connection
    	 * 3.Create a platform*/
    	EntityManager entityManager= entityManagerFactory.createEntityManager();
    	
    	/*4.Begin the transaction*/
    	EntityTransaction entityTransaction = entityManager.getTransaction();
    	entityTransaction.begin();
    	
    	//Converting JPQL into the sql language.
    	  Query query=entityManager.createQuery(updatee);
    	  
    	  query.setParameter("eemobilenumber",emobilenumber);
    	  query.setParameter("eemailid",eemailid);
    	  
    	  int result = query.executeUpdate();
    	  
          if(result!=0)
          {
        	  System.out.println("Employee Mobile Number updated");
          }
          else
          {
        	  System.out.println("No Data Found");
          }
    	entityTransaction.commit();
      
    }
    public void selectEmpDeatilsByUsingMobileNum(long mobileNum)
	 {
//		 String select ="select emp from EmployeeDetails emp where emp.empmobileNumber=:mb";
		 String select1 ="select emp from EmployeeDetails emp where emp.empmobilenumber=:mb";
		 /*1.Load the persistence.xml file*/
	    	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Employee_Mangement_System_By_Using_Hibernet");
	    	
	    
	    	/* 2.Establish the connection
	    	 * 3.Create a platform*/
	    	EntityManager entityManager= entityManagerFactory.createEntityManager();
	    	
	    	/*4.Begin the transaction*/
	    	EntityTransaction entityTransaction = entityManager.getTransaction();
	    	entityTransaction.begin();
	    	
		Query query=entityManager.createQuery(select1);
		
		query.setParameter("mb", mobileNum);
		try {
		EmployeeDetails emp=(EmployeeDetails)query.getSingleResult();
		System.out.println("Emp id     :"+emp.getEmpid());
		System.out.println("Emp name   :"+emp.getEmpname());
		System.out.println("Emp deptno :"+emp.getDeptno());
		System.out.println("Emp mobile :"+emp.getEmpmobilenumber());
		System.out.println("Emp email  :"+emp.getEmpemailid() );
		System.out.println("Emp salary :"+emp.getEmpsalary());
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("data not found");
		}
		
	 }

    //wahibernet program print the details of the employee by using employee deptno
	 public void selectEmployeeDetailsUsingDeptno(int deptno)
	 {
		 String select="select emp from EmployeeDetails emp where emp.deptno=?1";
		 /*1.Load the persistence.xml file*/
	    	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Employee_Mangement_System_By_Using_Hibernet");
	    	
	    
	    	/* 2.Establish the connection
	    	 * 3.Create a platform*/
	    	EntityManager entityManager= entityManagerFactory.createEntityManager();
	    	
	    	/*4.Begin the transaction*/
	    	EntityTransaction entityTransaction = entityManager.getTransaction();
	    	entityTransaction.begin();
		Query query=entityManager.createQuery(select);
		query.setParameter(1, deptno);
		try {
		List<EmployeeDetails> l1=query.getResultList();
		if(l1.isEmpty())
		{
		  System.out.println("No object is found");
		}
		else
		{
		 for(EmployeeDetails em:l1)
		 {
			 System.out.println(em);
			 System.out.println("*");
		 }
		}
		}
		catch (Exception e) {
			// TODO: handle exception
			
		}

	 }

	 
}
