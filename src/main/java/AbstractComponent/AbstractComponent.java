package AbstractComponent;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObjectclass.CartPage;
import PageObjectclass.oderPage;
import net.bytebuddy.asm.Advice.Return;

public class AbstractComponent {
	
	WebDriver driver;
	public AbstractComponent(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	
	
	@FindBy(css = "button[routerlink*=\"cart\"]")
	WebElement CartButton;

	@FindBy(css = "button[routerlink=\"/dashboard/myorders\"]")
	WebElement OrderPage;
	
	
	public oderPage goToOrderPage() {
		OrderPage.click();
		oderPage op= new oderPage(driver);
		return op;
	}
	
	public void waitLoadpage() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
	wait.until(ExpectedConditions.not(ExpectedConditions.titleIs("")));
	}
	public void waitUnitElementLoad() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class=\"toast-bottom-right toast-container\"]")));
	}
		
		
	public CartPage ClickOnCartButton() throws InterruptedException
	{
		Thread.sleep(3000);
	
		waitUnitElementLoad();
		CartButton.click();
		CartPage cart = new CartPage(driver);
		
		return cart;
	}
}
