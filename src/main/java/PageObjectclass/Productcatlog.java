package PageObjectclass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponent.AbstractComponent;

public class Productcatlog extends AbstractComponent {

	WebDriver driver;

	// create a constructor here it will run the 1st constructor only before ant
	// method
	public Productcatlog(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// List<WebElement> products =
	// driver.findElements(By.cssSelector("div[class*='col-lg-4']"));

	// driver.findElement(By.cssSelector("button[routerlink*=\"cart\"]")).click();

	@FindBy(css = "div[class*='col-lg-4']")
	List<WebElement> products;
//commit

	public List<WebElement> getProductList() {
		waitLoadpage();
		return products;
		
	}

	public void getProductByNameClickOnAddToCart(String proList) throws InterruptedException {
 Thread.sleep(2000);
		for (WebElement e : products) {
			if (e.getText().contains(proList)) {
				driver.findElement(By.xpath("//button[@class=\"btn w-10 rounded\"]")).click();
			}
		}
		
	}

	

}
