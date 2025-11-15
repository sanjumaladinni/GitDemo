package Sanju.FrameWorkds;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectclass.CartPage;
import PageObjectclass.CheckOutpage;
import PageObjectclass.ConfirmationPage;
import PageObjectclass.Productcatlog;
import PageObjectclass.oderPage;
import TestComponent.baseClass;



public class SubmitPage extends baseClass{

	/*
	 * Here if we get an error while running the @test then Open CMD and enter the
	 * C:\Users\MALADINS\eclipse\java-2023-06 and enter the -clean commend
	 * 
	 * Open eclipse market then enter TestNG M2E then delete it
	 */

	@Test(dataProvider = "getJsonDataSet", groups = "dataProvider")
	public void SubmitOder(HashMap<String, String> input) throws InterruptedException, IOException {

		Productcatlog ProductCatlogList = LandingPag.LoginApplication(input.get("userName"), input.get("password"));
		LandingPag.clickOnLoginButton();

		ProductCatlogList.getProductList();
		ProductCatlogList.getProductByNameClickOnAddToCart(input.get("proList"));
		CartPage cart = ProductCatlogList.ClickOnCartButton();
		cart.VerifyTheProduct(input.get("proList"));
		Assert.assertTrue(true, "The product is present in the cart.");
		CheckOutpage checkOut = cart.clickOncheckOutButton();

		String CountryName = "India";

		checkOut.SelecthCountry(CountryName);
		ConfirmationPage cp = checkOut.placeOrderButton();
		String actualPlaceMessage = cp.actualPlaceMessage();
		String expectedPlaceMessage = "Thankyou for the order.";

		Assert.assertEquals(actualPlaceMessage, expectedPlaceMessage.toUpperCase());

	}

	@Test(dataProvider = "getJsonDataSet", groups = "dataProvider")
	public void orderHistoryTest(HashMap<String, String> input){

		Productcatlog ProductCatlogList = LandingPag.LoginApplication(input.get("userName"), input.get("password"));
		LandingPag.clickOnLoginButton();
		oderPage op = ProductCatlogList.goToOrderPage();
		boolean bjbh = op.VerifyTheOrderDisplay(input.get("proList"));
		Assert.assertTrue(bjbh);
	}

	@DataProvider
	public Object[][] getJsonDataSet() throws IOException{

		List<HashMap<String, String>> data = GetJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\JsonDataReaderFile\\PurchesOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };
		
	}
	
	
	
	

//	@DataProvider
//	public Object[][] getDataset() {   
//	
//		return	new Object[][] {{"sanju1@gmail.com","Sanj@123","ADIDAS ORIGINAL"},{"devil124@gmail.com","Devil@123","ADIDAS ORIGINAL"}};
//	}

}
