package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseCLass;
import pomClasses.ContactsPage;
import pomClasses.CreateContactsPage;
import pomClasses.HomePage;

public class Tc004 extends BaseCLass {
	
	
	@Test(groups = {"smoke"})
	public void contacts001() throws EncryptedDocumentException, IOException {
		
		HomePage hp = new HomePage(driver);
		
		hp.clcickOnContactsMenu();
		
		ContactsPage cp = new ContactsPage(driver);
		
		cp.clickOnCreateContactIcon();
		
		String firstName = eU.getDataFromExcel("Contacts", 1, 1);
		String lastName = eU.getDataFromExcel("Contacts", 1, 2);
		String title = eU.getDataFromExcel("Contacts", 1, 3);
		
		
		CreateContactsPage ccp = new CreateContactsPage(driver);
		
		ccp.createContact(firstName, lastName, title);
		
	}

}
