package Testpkg;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Basepkg.Baseclass;

public class Easemytrip_Bookingtestpage extends Baseclass{
	
	WebDriver driver;
	
	@Test(priority=1)
	public void booking() throws Exception{
		homeobj.test2(); 
		bookingobj.test3();
		bookingobj.test4();
		bookingobj.test5();
		bookingobj.test6("maria@gmail.com");
	}
}