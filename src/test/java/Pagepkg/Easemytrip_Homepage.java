package Pagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Easemytrip_Homepage {
	WebDriver driver;
	//@FindBy(xpath="//*[@id=\"homepagemenuUL\"]/li[2]/a/span[2]")WebElement hotelbtn;
	@FindBy(xpath="//*[@id=\"frmcity\"]")WebElement location;
	@FindBy(xpath="//*[@id=\"fromautoFill\"]/ul/li[1]/div")WebElement place;
	@FindBy(xpath="//*[@id=\"a_Editbox13_show\"]")WebElement locationtwo;
	@FindBy(xpath="//*[@id=\"toautoFill\"]/ul/li[3]/div")WebElement placetwo;
	@FindBy(xpath="//*[@id=\"ddate\"]")WebElement datepicker;
	@FindBy(xpath="//*[@id=\"fiv_2_27/01/2026\"]")WebElement date;
	@FindBy(xpath="//*[@id=\"divSearchFlight\"]/input")WebElement search;
	
	
	public Easemytrip_Homepage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}
	
	
	
	@Test(priority=1)
	public void test2() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(location)).click();
		wait.until(ExpectedConditions.elementToBeClickable(place)).click();
		wait.until(ExpectedConditions.elementToBeClickable(locationtwo)).click();
		wait.until(ExpectedConditions.elementToBeClickable(placetwo)).click();
		wait.until(ExpectedConditions.elementToBeClickable(date)).click();
	    wait.until(ExpectedConditions.elementToBeClickable(search)).click();
	    
	    
		
		
		
	
	}
	
	@Test(priority=2)
	public void test3() {
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		datepicker.click();
		datepickermethod("August 2026","23");
		}
	}
	private void datepickermethod(String expmonth, String expdate) 
	{
		
		while(true)
		{
			WebElement month=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div"));
			System.out.println(month);
			String monthYear = month.getText();
			if(monthYear.equals(expmonth))
			{
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id=\"img2Nex\"]")).click();
			}
		}
	List<WebElement> date= driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
	for(WebElement d:date)
	{
		String datetext=d.getText();
		if(datetext.equals(expdate))
		{
			d.click();
			System.out.println("Date selected");
			break;
		}
	}
	}
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


