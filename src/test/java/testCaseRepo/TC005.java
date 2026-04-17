package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseCLass;
import pomClasses.ContactsPage;
import pomClasses.CreateContactsPage;
import pomClasses.HomePage;

public class TC005 extends BaseCLass{
	
	
	@Test(groups = {"system-testing","smoke"})
	public void contact() throws EncryptedDocumentException, IOException {
		
		
		HomePage homePage = new HomePage(driver);
		
		homePage.clcickOnContactsMenu();
		
		
		ContactsPage cP = new ContactsPage(driver);
		
		cP.clickOnCreateContactIcon();
		
		String lastName = eU.getDataFromExcel("Contacts", 4, 1);
		String  department= eU.getDataFromExcel("Contacts", 4, 2);
		String email = eU.getDataFromExcel("Contacts", 4, 3);
		String mobile = eU.getDataFromExcel("Contacts", 4, 4);
		
		
		CreateContactsPage ccp = new  CreateContactsPage(driver);
		
		ccp.createContact(lastName, department, email, mobile);
		
		
		
	
		
		
		
		
		
	}
		

}
