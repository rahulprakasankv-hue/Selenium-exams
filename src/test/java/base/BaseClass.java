package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page.LoginPage;
import page.ReloginPage;
import page.VerifyPage;

public class BaseClass {
	public static WebDriver driver;
	public LoginPage lp;
	public VerifyPage vp;
	public ReloginPage lrp;
	
	@BeforeTest
	public void opensetup() {
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void objMthd() {
		lp = new LoginPage(driver);
		vp =  new VerifyPage(driver);
		lrp = new ReloginPage(driver);
	}
	

}
