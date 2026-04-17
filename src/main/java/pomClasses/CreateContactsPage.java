package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactsPage {
	
	@FindBy(name = "firstname")
	private WebElement firstName;
	
	@FindBy(name = "lastname")
	private WebElement lastName;
	
	@FindBy(name = "title")
	private WebElement titleName;
	
	
	@FindBy(name = "department")
	private WebElement department;
	@FindBy(name = "email")
	private WebElement email;
	@FindBy(name = "mobile")
	private WebElement mobile;
	
	
	@FindBy(name = "mailingcity")
	private WebElement mailingCity;
	@FindBy(name = "mailingstate")
	private WebElement mailingState;
	@FindBy(name = "mailingcountry")
	private WebElement mailingCounty;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	
	public CreateContactsPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);

	}


	public WebElement getFirstName() {
		return firstName;
	}


	public WebElement getLastName() {
		return lastName;
	}


	public WebElement getTitleName() {
		return titleName;
	}


	public WebElement getDepartment() {
		return department;
	}


	public WebElement getEmail() {
		return email;
	}


	public WebElement getMobile() {
		return mobile;
	}


	public WebElement getMailingCity() {
		return mailingCity;
	}


	public WebElement getMailingState() {
		return mailingState;
	}


	public WebElement getMailingCounty() {
		return mailingCounty;
	}
	
	
	public WebElement getSaveButton() {
		return saveButton;
	}


	public void createContact(String fName, String lName, String title) {
		
		getFirstName().sendKeys(fName);
		
		getLastName().sendKeys(lName);
		
		getTitleName().sendKeys(title);
		
		getSaveButton().click();
		
		
		
	}
	
	public void createContact(String lastName, String department, String email, String mobile ) {
		
		getLastName().sendKeys(lastName);
		
		getDepartment().sendKeys(department);
		
		getEmail().sendKeys(email);
		
		getMobile().sendKeys(mobile);
		
		getSaveButton().click();
		
		
	}
	
	
	public void createContact(String lastname, String title, String email, String mailingCity, String mailingState, String mailingCountry) {
		
		
		getLastName().sendKeys(lastname);
		
		getTitleName().sendKeys(title);
		
		getEmail().sendKeys(email);
		
		getMailingCity().sendKeys(mailingCity);
		
		getMailingState().sendKeys(mailingState);
		
		getMailingCounty().sendKeys(mailingCountry);
		
		getSaveButton().click();
		
	}
	
	
	
	
	
}

