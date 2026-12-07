package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class VerifyTest extends BaseClass{
	
	@Test(priority = 1)
	public void msgTest() {
		String ExpMeg = vp.msgMthd();
		Assert.assertEquals(ExpMeg, "Logged In Successfully");
	}
	
	@Test(priority = 2)
	public void logouTest() throws Exception {
		vp.logoutMthd();
	}

}
