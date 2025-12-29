package Pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Easemytrip_Checkoutpage {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"txtEmailId\"]")WebElement emailbox;
	@FindBy(xpath="//*[@id=\"spnTransaction\"]")WebElement continuebtn;
	
	
	
	
	public Easemytrip_Checkoutpage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}
	
	public void test7(String email) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(emailbox)).click();	
		wait.until(ExpectedConditions.visibilityOf(emailbox)).sendKeys(email);
		wait.until(ExpectedConditions.elementToBeClickable(continuebtn)).click();
	
	}

}
