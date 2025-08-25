package jaxportal.pageobjects;

import java.util.List;

import javax.swing.text.Utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class adminportalCustomers extends Utilities {
	
WebDriver driver;
	
	public adminportalCustomers (WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[contains(text(),'Customers')]")
	WebElement gotocustomerpage;
	
	@FindBy(xpath = "//input[@placeholder = 'Search']")
	WebElement searchBox;
	
	@FindBy(xpath = "//div[@class = 'ng-star-inserted']/div")
	WebElement customersList;
	
	@FindBy(xpath = "//span[text() = 'Edit']")
	WebElement editCustomer;
	
	@FindBy (xpath = "//span[text() = 'View']")
	WebElement viewCustomer;
	
	@FindBy (xpath = "//div[@class='mat-mdc-select-arrow ng-tns-c1073613477-12']")
	WebElement customerTitle;
	
	@FindBy(xpath = "//div[@role = 'listbox']/mat-option[@role = 'option']")
	List<WebElement> customerTitleOptions;
	
	@FindBy(xpath="//input[@id=\"name-input\"]")
	WebElement nameofcustomer;
	
	@FindBy(xpath = "//input[@id=\"email-input\"]")
	WebElement emailofcustomer;
	
	@FindBy(xpath="//mat-select[@id=\"company-input\"]")
	WebElement companyofcustomer;
	
	@FindBy(xpath = "//mat-option[@role='option']/span")
	List<WebElement> customerCompanyOptions;
	
	@FindBy(xpath="//mat-select[@id=\"country-input\"]")
	WebElement customerCountry;
	
	@FindBy(xpath = "//mat-option[@role='option']/span")
	List<WebElement> customerCountryoption;

	@FindBy(xpath = "//input[@id=\"state-input\"]")
	WebElement stateofcustomer;
	
	@FindBy(xpath="//input[@id=\"zip-input\"]")
	WebElement zipcodeofcustomer;
	
	@FindBy(xpath="//span[contains(text(),' Edit Customer User ')]")
	WebElement editcustomer;
	
	@FindBy(xpath = "//span[contains(text(), 'Delete Customer User')]")
	WebElement deletecustomer;

	@FindBy(xpath="//span[contains(text(),' Confirm Delete ')]")
	WebElement confirmdeletecustomer;

	@FindBy(xpath ="//div[contains(text(),'Customer user deleted successfully')]")
	WebElement popupafterdelete;
	
	@FindBy(xpath = "//span[contains(text(),'Block Access')]")
	WebElement blockacess;
	
	@FindBy(xpath ="//span[contains(text(), ' Block Access ')]")
	WebElement confirmblockacess;
	
	@FindBy(xpath="//div[contains(text(),' Customer user blocked successfully')]")
	WebElement popupafterblock;
	
	@FindBy(xpath = "//span[contains(text(),'Unblock Access')]")
	WebElement unblockacess;
	
	@FindBy(xpath="//div[contains(text(),' Customer user unblocked successfully')]")
	WebElement popupafterunblock;
	
	@FindBy(xpath = "//button[contains(text(), 'All Customers')]")
	WebElement backtocustomerpage;
	
	@FindBy(xpath = "//input[@placeholder=\"Search\"]")
	WebElement searchinviewtabs;
	
	@FindBy(xpath = "//mat-select[@role=\"combobox\"]")
	WebElement changefilter;
	
	@FindBy(xpath = "//mat-option[@role='option']/span")
	List<WebElement> listoffilters;
	
	@FindBy(xpath="//span[contains(text(),'Industrial Gear Box')]")
	List<WebElement> gearboxcount;
	
	@FindBy(xpath="//span[contains(text(),'Reduction Gearbox')]")
	List<WebElement> reductiongearboxcount;
	
	@FindBy(xpath = "//span[contains(text(),'You')]")
	WebElement scrolltillthen;
	
	public void clickonCustomer() {
		gotocustomerpage.click();
	}
	
	public void searchCustomer(String keyword) {
		searchBox.clear();
		searchBox.sendKeys(keyword);
	}
	
	public void editCustomerbtn() {
		editCustomer.click();
	}
	
	public void editCustomerForm() throws InterruptedException {
		Thread.sleep(3000);
		customerTitle.click();
		for (WebElement option : customerTitleOptions) {
		    if (option.getText().contains("Mr.")) {
		        option.click();
		        break;
		    }
		}
		nameofcustomer.clear();
		nameofcustomer.sendKeys("Automation testing");
		emailofcustomer.clear();
		emailofcustomer.sendKeys("automationtestingpractice@yopmail.com");
		companyofcustomer.click();
		for(WebElement option : customerCompanyOptions) {
			if(option.getText().contains("Equipment test company")) {
				option.click();
				break;
			}
		}
		customerCountry.click();
		for(WebElement option : customerCountryoption) {
			if(option.getText().contains("USA")) {
				option.click();
				break;
			}
		}
		stateofcustomer.clear();
		stateofcustomer.sendKeys("TestHello");
		zipcodeofcustomer.clear();
		zipcodeofcustomer.sendKeys("883983");
		
		editcustomer.click();
	}	
	public void deletecustomer() {
		deletecustomer.click();
		confirmdeletecustomer.click();
		String hello = popupafterdelete.getText();
		System.out.println(hello);
	}
	public void blockacess() throws InterruptedException {
		blockacess.click();
		confirmblockacess.click();
		String block = popupafterblock.getText();
		System.out.println(block);
	}
	public void unblock() throws InterruptedException {
		unblockacess.click();
		Thread.sleep(2000);
		unblockacess.click();
		popupafterunblock.click();
	}
	public void viewcustomer() throws InterruptedException {
		viewCustomer.click();
//		searchinviewtabs.sendKeys("Industrial Gear Box");
		Thread.sleep(3000);
		changefilter.click();
		Thread.sleep(3000);
		for(WebElement option : listoffilters) {
			if(option.getText().contains("Equipment Name")) {
				option.click();
				break;
			}
		}
		Thread.sleep(3000);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", scrolltillthen);
		int count = gearboxcount.size();
		System.out.println("Number of Industrial Gear Box elements: " + count);
		int reductcount = reductiongearboxcount.size();
		System.out.println("Number of Reduction Gear Box element : " + reductcount);
	}
}
