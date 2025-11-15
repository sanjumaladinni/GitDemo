package PageObjectclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutpage extends AbstractMethodError {

	WebDriver driver;
	public CheckOutpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

//	Actions action = new Actions(driver);
//	action.moveToElement(driver.findElement(By.xpath("//input[@placeholder=\"Select Country\"]"))).click()
//			.sendKeys("India").build().perform();
//
//	action.moveToElement(driver.findElement(By.xpath("(//span[@class=\"ng-star-inserted\"])[2]"))).click().build()
//			.perform();
//
//	driver.findElement(By.cssSelector("a.action__submit ")).click();
	
	
	
	@FindBy(xpath = "//input[@placeholder=\"Select Country\"]")
	WebElement country;
	
	@FindBy(xpath = "(//span[@class=\"ng-star-inserted\"])[2]")
	WebElement clickCountry;
	
	@FindBy(css = "a.action__submit")
	WebElement placeOrder;
	
	
	public void SelecthCountry(String CountryName) {
		Actions action = new Actions(driver);
		action.moveToElement(country).click()
				.sendKeys(CountryName).build().perform();
		clickCountry.click();
//		action.moveToElement(clickCountry).click().build()
//		.perform();
		
	}
	
	public ConfirmationPage placeOrderButton() throws InterruptedException {
		Thread.sleep(2000);
		placeOrder.click();
		ConfirmationPage cp = new ConfirmationPage(driver);
		return cp;
	}
}
