package com.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Emp_Details")
public class EmployeeDetails 
{
	@Id
	@Column(name="Employee_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int empid;
	@Column(name="Employee_Name",nullable = false)
	private String empname;
	@Column(name="Employee_Salary" ,nullable = false)
	private double empsalary;
	@Column(name="Employee_Deptno",nullable = false)
	private int deptno;
	@Column(name="Employee_EmailID" ,nullable = false,unique = true)
	private String empemailid;
	@Column(name="Employee_MobileNumber",nullable = false,unique = true)
	private long empmobilenumber;
	
	public EmployeeDetails()
	{
		
	}

	public EmployeeDetails(int empid, String empname, double empsalary, int deptno, String empemailid,
			long empmobilenumber) {
		
		this.empid = empid;
		this.empname = empname;
		this.empsalary = empsalary;
		this.deptno = deptno;
		this.empemailid = empemailid;
		this.empmobilenumber = empmobilenumber;
	}

	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public String getEmpname() {
		return empname;
	}

	public void setEmpname(String empname) {
		this.empname = empname;
	}

	public double getEmpsalary() {
		return empsalary;
	}

	public void setEmpsalary(double empsalary) {
		this.empsalary = empsalary;
	}

	public int getDeptno() {
		return deptno;
	}

	public void setDeptno(int deptno) {
		this.deptno = deptno;
	}

	public String getEmpemailid() {
		return empemailid;
	}

	public void setEmpemailid(String empemailid) {
		this.empemailid = empemailid;
	}

	public long getEmpmobilenumber() {
		return empmobilenumber;
	}

	public void setEmpmobilenumber(long empmobilenumber) {
		this.empmobilenumber = empmobilenumber;
	}
	
	

}
