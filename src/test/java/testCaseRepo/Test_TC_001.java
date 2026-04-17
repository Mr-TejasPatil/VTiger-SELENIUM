package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseCLass;
import pomClasses.CreateNewLead;
import pomClasses.HomePage;
import pomClasses.LeadsPage;


@Listeners(genericUtility.ListnersImplementation.class)
public class Test_TC_001  extends BaseCLass{
	
	int i = 1;
	@Test(groups = {"regrssion"}, retryAnalyzer = genericUtility.RetryAnalyzerImplemntation.class)
	public void Leads_001() throws EncryptedDocumentException, IOException {
		HomePage hP = new HomePage(driver);
		
		hP.clickOnLeadMenu();
		
		LeadsPage lp = new LeadsPage(driver);
		
		lp.clickOnCreateNewLeadIcon();
		
		if(i<2) {
			i++;
		Assert.fail();
		}
		String fName = eU.getDataFromExcel("Leads", 1, 1);
		
		String lName = eU.getDataFromExcel("Leads", 1, 2);
		
		String company = eU.getDataFromExcel("Leads", 1, 3);
		
		CreateNewLead cNL = new CreateNewLead(driver);
		
		cNL.createNewLeaD(fName, lName, company);
		
		
	}
	@Test
	public void name() {
		
		System.out.println("Tejas");
	}
	

}
