package pomClasses;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class HomePage {
	
	@FindBy(xpath = "//td[@class=\"tabUnSelected\"]/a[text()='Leads']")
	private WebElement leadsMenu;
	
	@FindBy(xpath = "//a[text()='Contacts']")
	private WebElement contactsMenu;
	
	@FindBy(xpath = "//td[@class=\"small\"]/img[@src=\"themes/softed/images/user.PNG\"]")
	private WebElement accountsMenu;
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement signOut;
	
	
	public HomePage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}


	public WebElement getLeadsMenu() {
		return leadsMenu;
	}


	public WebElement getContactsMenu() {
		return contactsMenu;
	}


	public WebElement getAccountsMenu() {
		return accountsMenu;
	}


	public WebElement getSignOut() {
		return signOut;
	}
	
	
	public void clickOnLeadMenu() {
		
		getLeadsMenu().click();
		
	}
	
	public void clcickOnContactsMenu(){
		getContactsMenu().click();
	}
	
	
	public void signoutFunction(WebDriver driver) {
		SeleniumUtility sUtil = new SeleniumUtility();
		
		sUtil.mouseHovering(driver, getAccountsMenu());
		getSignOut().click();
	
	}
	

}
