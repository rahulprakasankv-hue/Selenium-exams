package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage{
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"username\"]") WebElement uname;
	@FindBy(xpath = "//*[@id=\"password\"]") WebElement upass;
	@FindBy(xpath = "//*[@id=\"submit\"]") WebElement subbtn;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void logMthd(String name,String pass) {
		uname.sendKeys(name);
		upass.sendKeys(pass);
	}
	
	public void subMthd() {
		subbtn.click();
	}
	
	public String passMthd() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("logged-in-successfully"));
		String ActUrl = driver.getCurrentUrl();
		return ActUrl;
		
		
	}

}
