package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseCLass;
import pomClasses.CreateNewLead;
import pomClasses.HomePage;
import pomClasses.LeadsPage;

public class TC_002 extends BaseCLass{
	
	@Test(groups = {"smoke", "funtionality", "regrssion"})
	public void leads_002() throws EncryptedDocumentException, IOException {
		HomePage homePage = new HomePage(driver);
		
		homePage.clickOnLeadMenu();
		
		LeadsPage leadsPage = new LeadsPage(driver);
		
		leadsPage.clickOnCreateNewLeadIcon();
		
		String lName = eU.getDataFromExcel("Leads", 4, 1);
		
		String company = eU.getDataFromExcel("Leads", 4, 2);
		String tilte = eU.getDataFromExcel("Leads", 4, 3);
		String leadSource = eU.getDataFromExcel("Leads", 4, 4);
		String noOFEmp = eU.getDataFromExcel("Leads", 4, 5);
		
		CreateNewLead cNL = new CreateNewLead(driver);
		
		cNL.createNewLeaD(lName, company, tilte, leadSource, noOFEmp);
		
		
		
		
		
	}
	
	
	
	
	
	
	

}
