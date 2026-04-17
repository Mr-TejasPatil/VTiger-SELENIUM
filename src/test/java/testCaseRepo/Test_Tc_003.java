package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseCLass;
import pomClasses.CreateNewLead;
import pomClasses.HomePage;
import pomClasses.LeadsPage;

public class Test_Tc_003  extends BaseCLass{
	
	@Test(groups = {"regrssion"})
	 public void Leads003() throws EncryptedDocumentException, IOException {
		 
		 HomePage hP = new HomePage(driver);
		
		 hP.clickOnLeadMenu();
		 
		 LeadsPage lP = new LeadsPage(driver);
		 
		 lP.clickOnCreateNewLeadIcon();
		 
		 String lName = eU.getDataFromExcel("Leads", 7, 1);
		 String company = eU.getDataFromExcel("Leads", 7, 2);
		 String mobile = eU.getDataFromExcel("Leads", 7, 3);
		 String email = eU.getDataFromExcel("Leads", 7, 4);
		 String city = eU.getDataFromExcel("Leads", 7, 5);
		 String state = eU.getDataFromExcel("Leads", 7, 6);
		 String country = eU.getDataFromExcel("Leads", 7, 7);
		 
		 CreateNewLead cnl = new CreateNewLead(driver);
		 
		 cnl.createNewLeaD(lName, company, mobile, email, city, state, country);
		 
		 
		 
	}

}
