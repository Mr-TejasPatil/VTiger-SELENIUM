package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import pomClasses.HomePage;
import pomClasses.LoginPage;

public class BaseCLass {
	
	
	public SeleniumUtility sU= new SeleniumUtility();
	public PropertiesUtility pU = new PropertiesUtility();
	public ExcelUtility eU = new ExcelUtility();
	
	public WebDriver driver;
	public static WebDriver  sDriver;
	
	
	
	@BeforeSuite(alwaysRun = true)
	public void bsConfing() {
		
		System.out.println("JDBC connections");
	}
	
	
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void bcConfig(@Optional("chrome") String BROWSER) throws IOException {
//		launch the browser and access the webPage
		
		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
			
		}else if(BROWSER.equals("edge")) {
			
//			WebDriverManager.edgedriver().setup();
			System.setProperty("webdriver.edge.driver", ".\\src\\main\\resources\\driver\\msedgedriver.exe");
			driver = new EdgeDriver();
			
		}else if(BROWSER.equals("firefox")) {
			
			driver = new FirefoxDriver();
			
		}else {
			
			driver = new ChromeDriver();
			
		}
		
		
		sDriver = driver;
		
		
		String url = pU.getDataFromProerties("url");
		
//		driver = new ChromeDriver();
		
		
		sU.accessApplication(driver, url);
		
		sU.maximizeWindow(driver);
		
		sU.implicityWait(driver, 15);
		
	
		
		
	}
	
	
	@BeforeMethod(alwaysRun = true)
	public void bmConfig() throws IOException {
//		Login Operation
		
		LoginPage lP = new LoginPage(driver);
		
		String UN = pU.getDataFromProerties("username");
		
		String PWD = pU.getDataFromProerties("password");
		
		
		
		lP.LoginApplication(UN, PWD);
		
		
		
	}
	
	
	@AfterMethod(alwaysRun = true)
	public void amConfig() {
		HomePage hP = new HomePage(driver);
		
		hP.signoutFunction(driver);
		
		
	}
	
	@AfterClass(alwaysRun = true)
	public void acConfig() {
		driver.quit();
	}
	
	
	@AfterSuite(alwaysRun = true)
	public void asConfig() {
		System.out.println("closed JDBC connection");
	}
	
	
	
	
	
	
	
	

}
