package Sanju.FrameWorkds;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestComponent.baseClass;
import TestComponent.retryMethod;

public class errorValidation extends baseClass {

	/*
	 * Here if we get an error while running the @test then Open CMD and enter the
	 * C:\Users\MALADINS\eclipse\java-2023-06 and enter the -clean commend
	 * 
	 * Open eclipse market then enter TestNG M2E then delete it
	 */

	@Test(groups = {"errorValidation"},retryAnalyzer = retryMethod.class)
	public void errorCheck() throws InterruptedException {
		LandingPag.LoginApplication("sanj@gml.com", "San@123");
		LandingPag.clickOnLoginButton();
		Assert.assertEquals("Incorrect email o password.", LandingPag.LoginErrorMessage());
	}


}
