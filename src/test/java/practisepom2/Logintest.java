package practisepom2;

import org.testng.annotations.Test;

import page.Loginpage;
import practisepom1.Baseclass;

public class Logintest extends Baseclass {
	
	@Test(priority=1)
	public void verifylogin() {
		
		Loginpage lg = new Loginpage(driver);
		lg.login();
		
	}

}
