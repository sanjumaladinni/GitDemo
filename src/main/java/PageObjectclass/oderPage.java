package PageObjectclass;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponent.AbstractComponent;

public class oderPage extends AbstractComponent{
WebDriver driver;

	public oderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	
	@FindBy(xpath = "//tbody//tr//td[2]")
	List<WebElement> productname;
	
	
	
	public boolean VerifyTheOrderDisplay(String proList) {
		for(WebElement e1:productname) {
			if(e1.getText().equalsIgnoreCase(proList)) {
				
			}
		}return proList != null;
	}
	
}
