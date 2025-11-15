package PageObjectclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent {//inheritance 

	
		
		WebDriver driver;
	//create a constructor here it will run the 1st constructor only before ant method 
		public LandingPage(WebDriver driver)
		{
			super(driver);//here we can pass the driver or veriables with help of super key (child to parent we are passing) 
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		
		
		//WebElement userEmail=driver.findElement(By.id("userEmail"));
//		WebElement userPassWords= driver.findElement(By.id("userPassword"));
//		WebElement logingcClick =driver.findElement(By.id("login"));
		
		@FindBy (id = "userEmail")
		WebElement userEmail;
		
		@FindBy(id = "userPassword")
		WebElement userPassWords;
		
		@FindBy(id = "login")
		WebElement logingcClick;
		
		@FindBy(xpath = "//div[text()=' Incorrect email or password. ']")
		WebElement LerrorMessage;
		
		
		//action methods to perfom the sendkey value 
		
		public Productcatlog LoginApplication(String mail,String password) {
			userEmail.sendKeys(mail);
			userPassWords.sendKeys(password);
			Productcatlog ProductCatlogList = new Productcatlog(driver);
			return ProductCatlogList;
		}
		
		
		public void goToUrl() {
			
			driver.get("https://rahulshettyacademy.com/client");
		}
		
		
		public void clickOnLoginButton() {
			logingcClick.click();
			
		}
		
	
		public String LoginErrorMessage() throws InterruptedException {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
			wait.until(ExpectedConditions.not(ExpectedConditions.titleIs("")));
					return	LerrorMessage.getText();
			 
		}
		
}
