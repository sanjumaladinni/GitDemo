package PageObjectclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import AbstractComponent.AbstractComponent;

public class ConfirmationPage extends AbstractComponent{
	
	WebDriver driver;
	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
	}
	
	//String actualPlaceMessage = driver.findElement(By.cssSelector("h1[class=\"hero-primary\"]")).getText();

	@FindBy(css = "h1[class=\"hero-primary\"]")
	WebElement PlaceMessage;
	
	
	public String actualPlaceMessage() {
		
	return PlaceMessage.getText();
}
}
