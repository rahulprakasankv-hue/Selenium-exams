package page;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VerifyPage {
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"loop-container\"]/div/article/div[1]/h1") WebElement msg;
	@FindBy(xpath = "//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a") WebElement logout;
	
	public VerifyPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String msgMthd() {
		String ActMes = msg.getText();
		return ActMes;
	}
	
	public void logoutMthd() throws Exception {
		File s =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("./SShot/logo.png"));
		Thread.sleep(4000);
		logout.click();
	}	

}
