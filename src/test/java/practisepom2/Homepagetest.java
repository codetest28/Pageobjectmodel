package practisepom2;

import org.testng.annotations.Test;

import page.Homepage;
import page.Loginpage;
import practisepom1.Baseclass;

public class Homepagetest extends Baseclass {
	//Loginpage lp;
	Homepage home;
	@Test(priority=2)
	public void verifyAction() {
		
		
		
		  Loginpage lp = new Loginpage(driver); 
		  home=lp.login();
		  home.sigin();
		 
		
		 
	}

}
