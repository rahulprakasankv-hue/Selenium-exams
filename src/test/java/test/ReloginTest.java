package test;




import org.testng.annotations.Test;

import base.BaseClass;

public class ReloginTest extends BaseClass{
	@Test(priority = 1)
	public void logTest() {
		lrp.logMthds("studentsss", "Password12345");
	}
	
	@Test(priority = 2)
	public void subTest() {
		lrp.subMthds();
	}
	
	@Test(priority = 3)
	public void errorTest() throws Exception {
		lrp.error();
	}
	

}
