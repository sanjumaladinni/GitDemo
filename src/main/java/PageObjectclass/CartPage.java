package PageObjectclass;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent{//inheritance 

	
		
		WebDriver driver;
	//create a constructor here it will run the 1st constructor only before ant method 
		public CartPage(WebDriver driver)
		{
			super(driver);//here we can pass the driver or veriables with help of super key (child to parent we are passing) 
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		
		// List<WebElement> cartList = driver.findElements(By.xpath("//h1[text()='My Cart']//following::h3"));
		
		@FindBy (xpath = "//h1[text()='My Cart']//following::h3")
		 List<WebElement> cartList;
		
		//driver.findElement(By.xpath("//span[text()='Total']//following::button")).click();
		
		@FindBy (xpath = "//span[text()='Total']//following::button")
		WebElement checkOutButton;

		public  void VerifyTheProduct(String proList ) throws InterruptedException{
			Thread.sleep(2000);
			for (WebElement e1 : cartList) {
				if (e1.getText().contains(proList)) {
				
				}
			}

		
		}
		
		public CheckOutpage clickOncheckOutButton( ) throws InterruptedException {
			Thread.sleep(2000);
			checkOutButton.click();
			
			CheckOutpage checkOut= new CheckOutpage(driver);
			return checkOut;
			
			
		}
		
		
		
}
