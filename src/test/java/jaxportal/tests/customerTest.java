package jaxportal.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import jaxportal.testcomponents.BaseTest;

public class customerTest extends BaseTest {
	
	@BeforeMethod(alwaysRun = true)
	public void loginToDashboard() {
		login.enteringtheemail();
		login.enteringthepass();
		login.loginsubmit();
	}
	@Test
	 public void editCustomer() throws InterruptedException {
		customer.clickonCustomer();
		customer.searchCustomer("akshit");
//		customer.editCustomerbtn();
//		customer.editCustomerForm();
//		customer.deletecustomer();
//		customer.blockacess();
//		customer.unblock();
		customer.viewcustomer();
	}
}
