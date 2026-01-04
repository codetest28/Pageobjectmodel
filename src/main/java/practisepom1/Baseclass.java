package practisepom1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;

import page.Loginpage;

public class Baseclass {
	public static  WebDriver driver;
	
	Loginpage lp;
	@BeforeMethod
	public void setup() {
		
		 driver  = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		Loginpage lp = new Loginpage(null);
		
		
		
	}
	
	

}
