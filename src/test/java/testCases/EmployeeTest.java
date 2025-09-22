package testCases;

import org.testng.annotations.Test;

import pageObjects.AddEmployee;
import pageObjects.DashBoard;
import pageObjects.PIM;
import testBase.BaseClass;

public class EmployeeTest extends BaseClass{
	
	@Test
	public void createEmployee() {
		
		DashBoard db = new DashBoard(driver);
		db.setLink();
		
		PIM p = new PIM(driver);
		p.setEmployee();
		
		AddEmployee emp = new AddEmployee(driver);
		emp.setFirstname("John");
		emp.setMiddlename("S");
		emp.setLastname("Sunny");
		emp.setSave();
		emp.setLicenseNum("645783876");
		
	}

}
