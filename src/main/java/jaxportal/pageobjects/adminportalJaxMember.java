package jaxportal.pageobjects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import jaxportal.abstractcomponents.Utilities;

public class adminportalJaxMember extends Utilities {
	WebDriver driver;
	
	public adminportalJaxMember(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//span[contains(text(),' JAX Members ')]")
	WebElement openjaxmember;
	
	@FindBy(xpath="//input[@ng-reflect-placeholder='Search']")
	WebElement searchfor;
	
	@FindBy(xpath="//span[contains(text(),'Add New Member')]")
	WebElement addnew;
	
	@FindBy(xpath="//div[@class='mat-mdc-dialog-surface mdc-dialog__surface']")
	WebElement newmemcard; 
	
	@FindBy(xpath="//input[@id='name-input']")
	WebElement nameofmembercard;
	
	@FindBy(xpath="//input[@id='email-input']")
	WebElement emailofmembercard;
	
	@FindBy(xpath="//mat-label[contains(text(),'Phone')]/parent::div/mat-form-field/div/div/div/input")
	WebElement phoneofmembercard;
	
	@FindBy(xpath="//mat-label[contains(text(),'Role')]/parent::div/mat-form-field/div/div/div/mat-select/div/div/div")
	WebElement rolofmembercard;
	
	@FindBy(xpath ="//button/span[contains(text(),'Send')]")
	WebElement sendinvitation;
	
	@FindBy(xpath="//span[contains(text(),'Admin')]")
	WebElement admininthelist;
	
	@FindBy(xpath=" //div[contains(text(),'New Member added successfully')]")
	WebElement verificationmessage;
	
	@FindBy(xpath="//span[contains(text(),'Edit')]")
	WebElement clickonedit;
	
	@FindBy(xpath="//span[contains(text(),' Edit Member ')]")
	WebElement editmember;
	
	@FindBy(xpath="//span[contains(text(),'Block Access')]/parent::button")
	WebElement blockaccess;
	
	@FindBy(xpath="//button[@ng-reflect-_mat-dialog-close='confirmed']/span[contains(text(),'Block Access')]")
	WebElement confirmblockaccess;
	
	@FindBy(xpath="//span[contains(text(),'Unblock Access')]/parent::button")
	WebElement unblockaccess;
	
	@FindBy(xpath="//button[@ng-reflect-_mat-dialog-close='confirmed']/span[contains(text(),'Unblock Access')]")
	WebElement confirmunblockaccess;
	
	@FindBy(xpath="//div[contains(text(),' Member updated successfully')]")
	WebElement verificationafterediting;
	
	@FindBy(xpath="//div[contains(text(),' Member blocked successfully']")
	WebElement verificationafterblock;
	
	@FindBy(xpath="//div[contains(text(),' Member unblocked successfully']")
	WebElement verificationafterunblock;
	
	@FindBy(xpath="//mat-select[contains(@aria-labelledby, 'mat-paginator-page-size-label')]")
	WebElement clickingonpagedropdown;
	
	@FindBy(xpath="//div[@role=\"listbox\"]")
	WebElement listtocome;
	
	@FindBy(xpath="//span[contains(text(),'Confirm Delete')]")
	WebElement confirmdelete;
	
	@FindBy(xpath="//div[contains(text(),'Member deleted successfully']")
	WebElement verificationondelete;
	
	@FindBy(xpath="//div[contains(text(),'Full Name')]")
	WebElement sortfullname;
	
	@FindBy(xpath="//div[contains(text(),'Email')]")
	WebElement sortemail;
	
	@FindBy(xpath="//div[contains(text(),'Role')]")
	WebElement sortrole;
	
	@FindBy(xpath="//div[contains(text(),'Last Access')]")
	WebElement sortlastacess;
	
	@FindBy(xpath="//classic-layout/fuse-loading-bar")
	WebElement loading;
	
	public void openjaxmemberpage() {
		openjaxmember.click();
	}
	public void searchformember(String nameofmember) {
		searchfor.sendKeys(nameofmember);
	}
	public void addnewmemberclick() {
		addnew.click();
		waitForElementToAppear(newmemcard);
	}
	public void addentriesfornewmember() throws InterruptedException {
		nameofmembercard.sendKeys("Demo");
		emailofmembercard.sendKeys("demoquality@yopmail.com");
		
		Thread.sleep(2000);
		rolofmembercard.click();
		waitForElementToAppear(admininthelist);
		
		List<WebElement> options = driver.findElements(By.xpath("//mat-option[@role='option']/span"));

		for (WebElement option : options) {
		    if (option.getText().contains("Admin")) {
		        option.click();
		        break;
		    }
		} 
		phoneofmembercard.sendKeys("9716213211");
		sendinvitation.click();
		waitForElementToAppear(verificationmessage);
		if(verificationmessage.isDisplayed()) {
			System.out.println("This is succesfull");
		}else {
			System.out.println("This is fail");
		}
	}
	public void editmember() throws InterruptedException {
		List<WebElement> rows = driver.findElements(By.cssSelector("div.grid.items-center.border-b"));
		for (WebElement row : rows) {
		    String fullName = row.findElement(By.cssSelector("div:nth-child(1)")).getText().trim();
		    if (fullName.equalsIgnoreCase("Demo")) {
		        row.findElement(By.xpath(".//button[span[text()='Edit']]")).click();
		    }
		}
	}
	public void deletemember() throws InterruptedException {
		List<WebElement> rows = driver.findElements(By.cssSelector("div.grid.items-center.border-b"));
		for (WebElement row : rows) {
		    String fullName = row.findElement(By.cssSelector("div:nth-child(1)")).getText().trim();
		    if (fullName.equalsIgnoreCase("Demo")) {
		        row.findElement(By.xpath(".//button[span[text()='Delete']]")).click();
		        waitForElementToAppear(confirmdelete);
		        confirmdelete.click();
		    }
		}
	}
	public void editinformation() throws InterruptedException {
        Thread.sleep(4000);
        nameofmembercard.click();
        nameofmembercard.clear();
		nameofmembercard.sendKeys("Akshit Sharma");
		emailofmembercard.click();
		emailofmembercard.clear();
		emailofmembercard.sendKeys("akshitqualityanalyst@yopmail.com");
		
		rolofmembercard.click();
		waitForElementToAppear(admininthelist);
		
		List<WebElement> options = driver.findElements(By.xpath("//mat-option[@role='option']/span"));

		for (WebElement option : options) {
		    if (option.getText().contains("Sales")) {
		        option.click();
		        break;
		    }
		} 
		phoneofmembercard.click();
		phoneofmembercard.clear();
		phoneofmembercard.sendKeys("9876533212");
		editmember.click();
		if(verificationafterediting.isDisplayed()) {
			System.out.println("successfull");
		}else {
			System.out.println("failed");
		}
	}
	public void blockmemberincard() throws InterruptedException {
		waitForElementToAppear(blockaccess);
		blockaccess.click();
		waitForElementToAppear(confirmblockaccess);
		confirmblockaccess.click();
//		if(verificationafterblock.isDisplayed()) {
//			System.out.println("Block successfull");
//		}else {
//			System.out.println("Block Unsuccessfull");
//		}
	}
	
	public void unblockmemberincard() throws InterruptedException {
		waitForElementToAppear(unblockaccess);
		unblockaccess.click();
		waitForElementToAppear(confirmunblockaccess);
		confirmunblockaccess.click();
//		if(verificationafterunblock.isDisplayed()) {
//			System.out.println("Block successfull");
//		}else {
//			System.out.println("Block Unsuccessfull");
//		}
	}
	
	public void itemperpage() throws InterruptedException {		
		
		WebElement dropdown = driver.findElement(By.xpath("//mat-select[contains(@aria-labelledby, 'mat-paginator-page-size-label')]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);
		waitForElementToAppear(listtocome);
		List<WebElement> pagenumbers = driver.findElements(By.xpath("//mat-option[@role='option']/span"));
		String itemperpage = "25";
		for (WebElement pagenum : pagenumbers) {
		    if (pagenum.getText().trim().contains(itemperpage)) {
		    	pagenum.click();
		        break;
		    }
		} 
		List<WebElement> rows = driver.findElements(By.cssSelector("div.grid.items-center.border-b"));
		System.out.println("No of element in row :" + rows.size());
		int itemPerPageInt = Integer.parseInt(itemperpage);
		if (rows.size() <= itemPerPageInt) {
		    System.out.println("Element count is within expected limit.");
		} else {
		    System.out.println("Element count exceeds the limit!");
		}
	}
	public List<String> sortedlist() {
		sortfullname.click();
	    waitForElementinvisible(loading);
	    List<String> fullNames = new ArrayList<>();
	    
	    List<WebElement> rows = driver.findElements(By.cssSelector("div.grid.items-center.border-b"));

	    for (WebElement row : rows) {
	        String fullName = row.findElement(By.cssSelector("div:nth-child(1)")).getText().trim();
	        fullNames.add(fullName);
	    }
	    return fullNames;
	}
	public List<String> sortedlistbyjava() {
		List<String> fullNames = new ArrayList<>();
	    List<WebElement> rows = driver.findElements(By.cssSelector("div.grid.items-center.border-b"));

	    for (WebElement row : rows) {
	        String fullName = row.findElement(By.cssSelector("div:nth-child(1)")).getText().trim();
	        fullNames.add(fullName);
	    }
	    Collections.sort(fullNames,String.CASE_INSENSITIVE_ORDER);
	    return fullNames;
	}
	public void checksorting() {
		List<String> sortedbyapp = sortedlist(); 
	    List<String> sortedByJava = sortedlistbyjava();
	    if (sortedbyapp.equals(sortedByJava)) {
	        System.out.println("Sorting is correct");
	    } else {
	        System.out.println("Sorting is incorrect");
	        System.out.println("Sorted from App: " + sortedbyapp);
	        System.out.println("Sorted By Java: " + sortedByJava);
	    }
	}
}
