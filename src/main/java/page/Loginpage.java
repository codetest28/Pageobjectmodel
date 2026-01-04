package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import practisepom1.Baseclass;

public class Loginpage  {

	WebDriver driver;
	@FindBy (id="user-name")
	WebElement username;
	
	@FindBy (id="password")
	WebElement pwd;
	
	@FindBy(id="login-button")
	WebElement signin;
	
	public Loginpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver , this);
		
	}
	
	
	public Homepage login() {
		username.sendKeys("standard_user");
		pwd.sendKeys("secret_sauce");
		signin.click();
		return new Homepage(driver);
		
		
		
	}
}
