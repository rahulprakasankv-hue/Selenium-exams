package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class LoginTest extends BaseClass{
	
	@Test(priority = 1)
	public void logTest() {
		lp.logMthd("student", "Password123");
	}
	
	@Test(priority = 2)
	public void subTest() {
		lp.subMthd();
	}
	
	@Test(priority = 3)
	public void passTest() {
		String ExpUrl = lp.passMthd();
		Assert.assertEquals(ExpUrl, "https://practicetestautomation.com/logged-in-successfully/");
		System.out.println("Login Successfull");
	}
	

}
