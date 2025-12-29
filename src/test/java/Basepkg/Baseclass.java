package Basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import Pagepkg.Easemytrip_Bookingpage;
import Pagepkg.Easemytrip_Checkoutpage;
import Pagepkg.Easemytrip_Homepage;


public class Baseclass {
	public static WebDriver driver;
	public Easemytrip_Homepage homeobj;
	public Easemytrip_Bookingpage bookingobj;
	public Easemytrip_Checkoutpage checkoutobj;
	
	@BeforeClass
	public void setup() {
		
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--incognito");
	
		driver = new ChromeDriver(options);
		driver.get("https://www.easemytrip.com");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod 
	public void objectmethod() {
		 homeobj = new Easemytrip_Homepage(driver);
		 bookingobj = new Easemytrip_Bookingpage(driver);
		 checkoutobj = new Easemytrip_Checkoutpage(driver);
	}
	

}
