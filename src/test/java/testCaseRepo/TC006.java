package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseCLass;
import pomClasses.ContactsPage;
import pomClasses.CreateContactsPage;
import pomClasses.HomePage;

public class TC006 extends BaseCLass{
	
	
	@Test(groups = {"system-testing"})
	public void contact003() throws EncryptedDocumentException, IOException {
		
		HomePage hp = new HomePage(driver);
		
		hp.clcickOnContactsMenu();
		
		ContactsPage cp = new ContactsPage(driver);
		
		cp.clickOnCreateContactIcon();
		
		String lastName = eU.getDataFromExcel("Contacts", 7, 1);
		String title= eU.getDataFromExcel("Contacts", 7, 2);
		String email= eU.getDataFromExcel("Contacts", 7, 3);
		String mailingCity= eU.getDataFromExcel("Contacts", 7, 4);
		String mailingState= eU.getDataFromExcel("Contacts", 7, 5);
		String mailingCountry= eU.getDataFromExcel("Contacts", 7, 6);
		
		
		CreateContactsPage ccp = new CreateContactsPage(driver);
		
		ccp.createContact(lastName, title, email, mailingCity, mailingState, mailingCountry);
		
	}

}
