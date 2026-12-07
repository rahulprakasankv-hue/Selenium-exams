package page;

import java.io.File;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ReloginPage {
WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"username\"]") WebElement uname;
	@FindBy(xpath = "//*[@id=\"password\"]") WebElement upass;
	@FindBy(xpath = "//*[@id=\"submit\"]") WebElement subbtn;
	
	public ReloginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void logMthds(String name,String pass) {
		uname.sendKeys(name);
		upass.sendKeys(pass);
	}
	
	public void subMthds() {
		subbtn.click();
	}
	
	public void error() throws Exception   {
		
		JavascriptExecutor js_one = (JavascriptExecutor)driver;// to scroll down the window in the opened page
		js_one.executeScript("scrollBy(0,2000)");
		
		File s =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("./SShot/error.png"));
	}	

}
