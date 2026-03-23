package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	public HomePage(WebDriver driver) {
		super(driver);
	}
		// TODO Auto-generated constructor stub
	
	
	@FindBy(xpath="//div[@id='nav-link-accountList']//a[contains(@class,'nav-progressive-attribute')]")
	WebElement signin;
	
	@FindBy(xpath="//a[@id='nav-orders)]")
	WebElement orders;
	
	
	//input[@id='twotabsearchtextbox']
	
	
	
		
		
		


		
		
				
		
		
		
		
		
		public void clickMyAccount() {
			signin.click();		}
		
		public void clickRegister() {
			orders.click();		}
		
	

}
