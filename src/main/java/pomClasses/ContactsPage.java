package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This is for create new Contact from Web Page.
 * @author tejas
 * @version 27-03-26
 */
public class ContactsPage {
	
	
	@FindBy(xpath = "//img[@title=\"Create Contact...\"]")
	private WebElement createNewContacts;
	
	
	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getCreateNewContacts() {
		return createNewContacts;
	}
	
	
	public void clickOnCreateContactIcon(){
		getCreateNewContacts().click();
	}
	
	
	

}
