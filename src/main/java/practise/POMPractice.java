package practise;

import java.io.IOException;
import java.sql.Driver;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import genericUtility.BaseCLass;
import genericUtility.ExcelUtility;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import pomClasses.ContactsPage;
import pomClasses.CreateContactsPage;
import pomClasses.CreateNewLead;
import pomClasses.HomePage;
import pomClasses.LeadsPage;
import pomClasses.LoginPage;

public class POMPractice extends BaseCLass {
	
	


		
//		WebDriver driver = new ChromeDriver();
//		
//		PropertiesUtility pU = new PropertiesUtility();
//		
//		String dataFromProertiesURL = pU.getDataFromProerties("url");
//
//		SeleniumUtility sU = new SeleniumUtility();
//		
//		
//		
//		sU.accessApplication(driver, dataFromProertiesURL);
//		
//		sU.maximizeWindow(driver);
//		
//		sU.implicityWait(driver, 15);
//		
//		
//		String dataFromProertiesUn = pU.getDataFromProerties("username");
//		
//		String dataFromProertiesPWD = pU.getDataFromProerties("password");
//		
//		
//		LoginPage loginPage = new LoginPage(driver);
//		
//		loginPage.LoginApplication(dataFromProertiesUn, dataFromProertiesPWD);
		
		
		
	
			
//		homePage.clickOnLeadMenu(driver);
		
		
//		LeadsPage leadsPage = new LeadsPage(driver);
//		
//		
//		leadsPage.clickOnCreateNewLeadIcon();
//		WebDriver driver;
		public ExcelUtility eU = new ExcelUtility();
		public HomePage homePage = new HomePage(driver);
		
		
		
		@Test
		public void testCase() throws EncryptedDocumentException, IOException {
				
				
				homePage.clcickOnContactsMenu();
				
				ContactsPage contactsPage = new ContactsPage(driver);
				
				contactsPage.clickOnCreateContactIcon();
		//		CreateNewLead createNewLead = new CreateNewLead(driver);
				
				CreateContactsPage createContactsPage = new CreateContactsPage(driver);
				
				
				
				String fName = eU.getDataFromExcel("Contacts", 1, 1);
				
				String lName = eU.getDataFromExcel("Contacts", 1, 2);
				
				String title = eU.getDataFromExcel("Contacts", 1, 3);
				
				createContactsPage.createContact(fName, lName, title);	
		
		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		

}
