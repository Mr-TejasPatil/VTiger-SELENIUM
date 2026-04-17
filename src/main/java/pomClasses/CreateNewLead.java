package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import genericUtility.SeleniumUtility;

public class CreateNewLead {
	
	
		@FindBy(name = "firstname")
		private WebElement firstName;
		
		@FindBy(name = "lastname")
		private WebElement lastName;
		
		@FindBy(name = "company")
		private WebElement comapnyName;
		
		@FindBy(name = "designation")
		private WebElement titleName;
		
		@FindBy(name = "leadsource")
		private WebElement leadSourse;
		
		
		@FindBy(name = "noofemployees")
		private WebElement noOFEmployees;
		
		
		@FindBy(name = "mobile")
		private WebElement mobile;

		@FindBy(name = "email")
		private WebElement email;
		
		@FindBy(name = "city")
		private WebElement city;
		
		@FindBy(name = "state")
		private WebElement state;
		
		
		@FindBy(name = "country")
		private WebElement country;
		
		@FindBy(xpath = "//input[@title='Save [Alt+S]']")
		private WebElement saveButton;
		
		
		public CreateNewLead(WebDriver driver) {
			
			PageFactory.initElements(driver, this);
		}
		
		
		
		
		
		
		public WebElement getFirstName() {
			return firstName;
		}






		public WebElement getLastName() {
			return lastName;
		}






		public WebElement getComapnyName() {
			return comapnyName;
		}






		public WebElement getTitleName() {
			return titleName;
		}






		public WebElement getLeadSourse() {
			return leadSourse;
		}






		public WebElement getNoOFEmployees() {
			return noOFEmployees;
		}






		public WebElement getMobile() {
			return mobile;
		}






		public WebElement getEmail() {
			return email;
		}






		public WebElement getCity() {
			return city;
		}






		public WebElement getState() {
			return state;
		}






		public WebElement getCountry() {
			return country;
		}






		public WebElement getSaveButton() {
			return saveButton;
		}




			
		/**
		 * 
		 * @param firstName
		 * @param lName
		 * @param company
		 */
		public void createNewLeaD(String firstName, String lName, String company) {
			
			getFirstName().sendKeys(firstName);
			
			getLastName().sendKeys(lName);
			
			getComapnyName().sendKeys(company);
			
			
			getSaveButton().click();
			
			
		}
		
		public void createNewLeaD(String lname, String company, String title, String leadSource, String noOfEmployees) {
			
			
			getLastName().sendKeys(lname);
			
			getComapnyName().sendKeys(company);
			
			getTitleName().sendKeys(title);
			
			
			new SeleniumUtility().selectOptionByValue(getLeadSourse(), leadSource);
			
			
			getNoOFEmployees().sendKeys(noOfEmployees);
			
			getSaveButton().click();
			
		}
		
		
		
		public void createNewLeaD(String lname, String company, String mobile, String email, String city,String state, String country){
			
			getLastName().sendKeys(lname);
			
			getComapnyName().sendKeys(company);
			
			getMobile().sendKeys(mobile);
			
			getEmail().sendKeys(email);
			
			getCity().sendKeys(city);
			
			getState().sendKeys(state);
			
			getCountry().sendKeys(country);
			
			getSaveButton().click();
			
			
		}
		
		
		
		
		
	
		
		
		
		
		
		
		

}
