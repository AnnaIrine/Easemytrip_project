package Testpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Basepkg.Baseclass;
import Pagepkg.Easemytrip_Homepage;

public class Easemytrip_Homepagetest extends Baseclass{
	
	WebDriver driver;
	
	@Test(priority=1)
	public void location(){
		homeobj.test2();
		
	}
	
	@Test(priority=3)
	public void datepicker(){
		homeobj.test3();
		
	
	
	
	
	
	

}
}