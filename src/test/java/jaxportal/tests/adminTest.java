package jaxportal.tests;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import jaxportal.testcomponents.BaseTest;

public class adminTest extends BaseTest{
	
	
	@BeforeMethod(alwaysRun = true)
	public void loginToDashboard() {
		login.enteringtheemail();
		login.enteringthepass();
		login.loginsubmit();
	}
	
	@Test(groups = {"regression"})
	public void verifyDashboardCounts() {

		dashboard.criticalCount();
		dashboard.warningtext();
		dashboard.allgoodtext();
		dashboard.allwellcount();
		dashboard.actionrequiredcount();
		dashboard.immediateactioncount();
	}
	@Test(groups = {"regression"})
	public void verifyandComaparethecounts() {
		dashboard.verifywarningtoactionrequired();
		dashboard.verifycriticaltoimmediate();
		dashboard.verifytheallgoodtoallwell();
	}
	@Test(groups= {"regression"})
	public void validatePercentageCalculations() {
		dashboard.checkThePercentageForAllWell();
		dashboard.checkThePercentageForActionRequired();
		dashboard.checkThePercentageForImmediateAction();
	}
	@Test(groups= {"regression"})
	public void verifyCalendarDateRangeCalculation() {
		dashboard.opencalender();
		dashboard.datepicker();
		dashboard.calendardatepicker("2025","Mar","13");
		dashboard.calendardatepicker("2025","Mar","20");
		dashboard.calculatewithcalender();
	}
//	@DataProvider(name = "companyNames")
//	public Object[][] getCompanies() {
//		return new Object[][] {
//			{"All Companies"},
//			{"JAX Incorporated"},
//			{"Equipment test company"}
//		};
//	}
	@Test(groups= {"regression"})
	public void validateCompanySelection() throws InterruptedException{
		List<String> companyNames = new ArrayList<>();

	    dashboard.selectcountries();
	    List<WebElement> companyElements = driver.findElements(By.xpath("//div[@role='listbox']//span[@class='mdc-list-item__primary-text']"));
	    for (WebElement element : companyElements) {
	    	String name = element.getText().trim();
	        companyNames.add(name);
	    }
	    
	    System.out.println(companyNames);
	    for (int i = 0; i < companyNames.size(); i++) {
	        String companyName = companyNames.get(i);
	        System.out.println("Running for company: " + companyName);
	        dashboard.companyselector(companyName,i); 
	    }
	}
	@Test(groups= {"regression"})
	public void hoverovergraph() {
		dashboard.hoverongraph(); 
	}
	
	@Test(groups= {"smoke"})
	public void jaxmember() throws InterruptedException {
		jaxmember.openjaxmemberpage();
//		jaxmember.addnewmemberclick();
//		jaxmember.addentriesfornewmember();
//		jaxmember.searchformember("Demo");
//		jaxmember.editmember();
//		jaxmember.deletemember();
//		jaxmember.editinformation();
//		jaxmember.blockmemberincard();
//		jaxmember.unblockmemberincard();
//		jaxmember.itemperpage();
		jaxmember.checksorting();
	}
}
