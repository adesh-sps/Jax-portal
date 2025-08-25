package jaxportal.pageobjects;


import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import jaxportal.abstractcomponents.Utilities;
import org.openqa.selenium.interactions.Actions; 

public class adminportalDashboard extends Utilities{
	WebDriver driver;
	public adminportalDashboard(WebDriver driver) {
		//initialization
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[contains(text(),'Critical')]/preceding-sibling::div")
	WebElement critial;
	
	@FindBy(xpath="//div[contains(text(),'Warning')]/preceding-sibling::div")
	WebElement warningtext;
	
	@FindBy(xpath="//div[contains(text(),'All Good')]/preceding-sibling::div")
	WebElement allgoodtext;
	
	@FindBy(xpath="//span[text()=\"All's Well\"]/parent::div/following-sibling::span[not(contains(text(),'%'))]")
	WebElement allwell;
	
	@FindBy(xpath="//span[text()='Action Required']/parent::div/following-sibling::span[not(contains(text(),'%'))]")
	WebElement actionrequired;
	
	@FindBy(xpath="//span[text()='Immediate Action Required']/parent::div/following-sibling::span[not(contains(text(),'%'))]")
	WebElement ImmediateAction;
	
	@FindBy(xpath="//span[text()=\"All's Well\"]/parent::div/following-sibling::span[contains(text(),'%')]")
	WebElement percentageofallwell;
	
	@FindBy(xpath ="//span[text()='Action Required']/parent::div/following-sibling::span[contains(text(),'%')]")
	WebElement percentageofactionrequired;
	
	@FindBy(xpath = "//span[text()='Immediate Action Required']/parent::div/following-sibling::span[contains(text(),'%')]")
	WebElement percentageofimmediate;
	
	@FindBy(xpath ="//mat-datepicker-toggle/button[@aria-label='Open calendar']")
	WebElement calenderclick;
	
	@FindBy(xpath ="//mat-calendar[@id='mat-datepicker-0']")
	WebElement fullcalender;
	
	@FindBy(xpath = "//button[@aria-label='Choose month and year']")
	WebElement yearselector;
	
	@FindBy(xpath="//app-kpi-cards[@class='ng-star-inserted']")
	WebElement kpiwait;
	
	@FindBy(xpath = "//tbody[@class='mat-calendar-body']")
	WebElement yearTable;
	
	@FindBy(xpath = "//div[contains(text(),'Performance Ratio')]/following-sibling::div[contains(text(),'No test results found')]")
	WebElement performacenotext;
	
	@FindBy(xpath= "//div[contains(text(),'Component Type')]/following-sibling::div[contains(text(),'No test results found')]")
	WebElement componenttypenotext;
	
	@FindBy(xpath="//app-kpi-cards/div/div/mat-spinner")
	WebElement loader;
	
	@FindBy(xpath="//mat-select[@role='combobox']/div/div/span/span[contains(text(),'All Companies')]")
	WebElement selectcountry;
	
	@FindBy(xpath="//div[@id='company-select-panel']")
	WebElement listofcountries;
	
	@FindBy(xpath ="//h1[contains(text(),'Dashboard')]")
	WebElement dashboardtext;
	
	@FindBy(xpath="//mat-option[@role='option']/span[contains(text(),'JAX Incorporated')]")
	WebElement companyjaxwatingtime;
	
	@FindBy(xpath="//mat-option[@role='option']/span[contains(text(),'Equipment test company')]")
	WebElement companyeqipmentwatingtime;
	
	private int getCount(WebElement element) {
	    return Integer.parseInt(element.getText().trim());
	}
	
	public String returText(WebElement element) {
		return element.getText();
	}
	
	public void criticalCount() {
		returText(critial);
	}
	public void warningtext() {
		returText(warningtext);
	}
	public void allgoodtext() {
		returText(allgoodtext);
	}
	public void allwellcount() {
		returText(allwell);
	}
	public void actionrequiredcount() {
		returText(actionrequired);
	}
	public void immediateactioncount() {
		returText(ImmediateAction);
	}
	
	public void verifytheallgoodtoallwell() {
		String goodcount = allgoodtext.getText();
		String allcount = allwell.getText();
		if(goodcount.compareTo(allcount)==0) {
			System.out.println("The All good is equal to All's well");
		}else {
			System.out.println("Not Matched");
		}
	}
	public void verifywarningtoactionrequired() {
		String warcount = warningtext.getText();
		String actioncount = actionrequired.getText();
		if(warcount.compareTo(actioncount)==0) {
			System.out.println("The warning number is equal to Action required number");
		}else {
			System.out.println("Not Matched");
		}
	}
	public void verifycriticaltoimmediate() {
		String criccount = critial.getText();
		String immediatecount = ImmediateAction.getText();
		if(criccount.compareTo(immediatecount)==0) {
			System.out.println("The Critical number is equal to Immediate action required number");
		}else {
			System.out.println("Not Matched");
		}
	}
	public void percentagecalculation() {
		
	}
	public void checkThePercentageForAllWell() {
	    int number1 = getCount(allgoodtext);
	    int number2 = getCount(warningtext);
	    int number3 = getCount(critial);
	    
	    int sum = number1 + number2 + number3;
	    
	    if(number1 != 0 ) {
	    	
	    	double percent = ((double) number1 / sum) * 100;
		    long roundedPercent = Math.round(percent);
		    String perceofallwell = percentageofallwell.getText();
		    perceofallwell = perceofallwell.replace("%", "");
		    long actualPercent = Long.parseLong(perceofallwell);
		    if (roundedPercent == actualPercent) {
		        System.out.println("The percentage of all's well is correct : " + roundedPercent + "%");
		    } 
	    }
	    else {
	    	System.out.println("All well is zero");
	    } 
	}
	
	public void checkThePercentageForActionRequired() {
		int number1 = getCount(allgoodtext);
	    int number2 = getCount(warningtext);
	    int number3 = getCount(critial);

	    int sum = number1 + number2 + number3;
	    if(number2!=0) {
	    	double percent = ((double) number2 / sum) * 100;
		    long roundedPercent = Math.round(percent);

		    String perceofallwell = percentageofactionrequired.getText();
		    perceofallwell = perceofallwell.replace("%", "");

		    long actualPercent = Long.parseLong(perceofallwell);

		    if (roundedPercent == actualPercent) {
		        System.out.println("The percentage of Action Require is correct : " + roundedPercent + "%");
		    } else {
		        System.out.println("Not correct");
		    }
	    }else {
	    	System.out.println("Action Required is zero");
	    }
	}
	
	public void checkThePercentageForImmediateAction() {
		int number1 = getCount(allgoodtext);
	    int number2 = getCount(warningtext);
	    int number3 = getCount(critial);
	    
	    int sum = number1 + number2 + number3;
	    if(number3!=0) {
	    	double percent = ((double) number3 / sum) * 100;
		    long roundedPercent = Math.round(percent);

		    String perceofallwell = percentageofimmediate.getText();
		    perceofallwell = perceofallwell.replace("%", "");

		    long actualPercent = Long.parseLong(perceofallwell);

		    if (roundedPercent == actualPercent) {
		        System.out.println("The percentage of Immediate Action Required is correct : " + roundedPercent + "%");
		    } else {
		        System.out.println("Not correct");
		    }
	    } else {
	    	System.out.println("Immediate Action is zero");
	    }
	    
	}
	public void opencalender() {
		waitForElementToAppear(kpiwait);
		calenderclick.click();
	}
	public void datepicker() {
		waitForElementToAppear(fullcalender);
		String currentyear = yearselector.getText();
		System.out.println(currentyear);
		yearselector.click();
	}
	
	public void calendardatepicker(String year,String month,String date) {
		List<WebElement> allYears = driver.findElements(By.xpath("//td[@role='gridcell']//span[contains(@class, 'mat-calendar-body-cell-content')]"));
		for (WebElement yearElement : allYears) {
		    String yearText = yearElement.getText().trim();
		    if (yearText.equals(year)) {
		        yearElement.click();
		        break;
		    }
		}
		List<WebElement> allmonth = driver.findElements(By.xpath("//span[contains(@class, 'mat-calendar-body-cell-content')]"));
		for (WebElement span : allmonth) {
		    if (span.getText().trim().equals(month)) {
		        span.click();
		        break;
		    }
		}
		List<WebElement> alldate = driver.findElements(By.xpath("//span[contains(@class, 'mat-calendar-body-cell-content mat-focus-indicator')]"));
		for(WebElement findate : alldate) {
			if(findate.getText().trim().equals(date)) {
				findate.click();
				break;
			}
		}
	}
	
	public void calculatewithcalender() {
//		waitForElementToAppear(loader);
//		waitForElementToDiappear(loader);
		
		int cric = getCount(critial);
	    int war = getCount(warningtext);
	    int good = getCount(allgoodtext);
		
		if(cric == 0 && war == 0 && good == 0 && performacenotext.getText().equals("No test results found")) {
			System.out.println("All component is zero");
		}else {
			checkThePercentageForAllWell();
			checkThePercentageForImmediateAction();
			checkThePercentageForActionRequired();
		}
	}
	public void handleloader() {
		waitForElementToAppear(loader);
		waitForElementToDiappear(loader);
	}			
	public int[] comparecompanyvalue() {
		waitForElementToAppear(kpiwait);
		int cric = getCount(critial);
	    int war = getCount(warningtext);
	    int good = getCount(allgoodtext);
	    
	    System.out.println("Critical: " + cric + ", Warning: " + war + ", Good: " + good);
	    return new int[] {cric, war, good};
	}
	
	public void waititing() {
		waitForElementToAppear(kpiwait);
		selectcountry.click();
		waitForElementToAppear(listofcountries);
		waitForElementToAppear(companyjaxwatingtime);
	}
	public void selectcountries() throws InterruptedException {
        selectcountry.click();
        waitForElementToAppear(companyjaxwatingtime);
	}
	public void hoverongraph() {
		Actions actions = new Actions(driver);
		WebElement allwell = driver.findElement(By.xpath("//*[name()=\"g\" and @seriesName=\"AllxsxWell\"]"));
//		WebElement actionrequired = driver.findElement(By.xpath("//*[name()='g' and @seriesName='ActionxRequired']"));
//		WebElement immidiateactionrequired = driver.findElement(By.xpath("//*[name()='g' and @seriesName='ImmediatexActionxRequired']"));
		actions.moveToElement(allwell);
//		actions.moveToElement(actionrequired);
//		actions.moveToElement(immidiateactionrequired);
		WebElement tooltip = driver.findElement(By.xpath("//div[@class=\"apexcharts-tooltip-series-group apexcharts-tooltip-series-group-0 apexcharts-active\"]/div"));
		System.out.println("text= " + tooltip.getText());
	}
	public void companyselector(String companyname,int index) {
		if (index!=0) {
			System.out.println("hello");
			dashboardtext.click();
			System.out.println("hii");
			selectcountry.click();
			System.out.println("ther");
			waitForElementToAppear(companyjaxwatingtime);
            System.out.println("Working");
        }
	    List<WebElement> allCompanies = driver.findElements(
	        By.xpath("//div[@role='listbox']//span[@class='mdc-list-item__primary-text']")
	    );

	    for (WebElement company : allCompanies) {
	        if (company.getText().trim().equals(companyname)) {
	        	System.out.println("Clicking for company : " + companyname );
        		company.click();
	            break;
	        }
	    }
	    if (companyname.equals("All Companies")) {
	        comparecompanyvalue();
	    } else {
	    	handleloader();
	        comparecompanyvalue();
	    }
	}
}