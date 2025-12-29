package Pagepkg;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Easemytrip_Bookingpage {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"rdate\"]")WebElement returndate;
	@FindBy(xpath="//*[@id=\"fiv_5_30/01/2026\"]")WebElement datetwo;
	@FindBy(xpath="//*[@id=\"BK_0\"]")WebElement button;
	
	@FindBy(xpath="//*[@id=\"titleAdult0\"]")WebElement title;
	@FindBy(xpath="//*[@id=\"txtFNAdult0\"]")WebElement fname;
	@FindBy(xpath="//*[@id=\"txtLNAdult0\"]")WebElement lname;
	@FindBy(xpath="//*[@id=\"txtEmailAdult0\"]")WebElement email;
	@FindBy(xpath="//*[@id=\"txtCPhoneAdult0\"]")WebElement phn;
	
	@FindBy(xpath="//*[@id=\"spnTransaction\"]")WebElement continuebtn;

	
	@FindBy(xpath="//*[@id=\"txtEmailId\"]")WebElement contact1;
//	@FindBy(xpath="//*[@id=\"txtCPhone\"]")WebElement contact2;
	@FindBy(xpath="//*[@id=\"divInsuranceTab\"]/div[3]/div[3]/label/span")WebElement checkbox;
	
	
	
	
	
	
	public Easemytrip_Bookingpage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}
	
	
	
	@Test(priority=1)
	public void test3() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(returndate)).click();
		wait.until(ExpectedConditions.elementToBeClickable(datetwo)).click();
		wait.until(ExpectedConditions.elementToBeClickable(button)).click();
		wait.until(ExpectedConditions.elementToBeClickable(title)).click();	
			
		
		
	}
	
	@Test(priority=2)
	public void test4() {
		Select ob1 = new Select(title);
		ob1.selectByVisibleText("Ms");
		title.click();
	}
	
	@Test

	public void test5() throws Exception {
		
		FileInputStream f=new FileInputStream("C:\\Users\\hp\\Desktop\\selenium works\\Datadrivenprogram.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(f);   //excel workbook
		XSSFSheet sh=wb.getSheet("data");      //sheet details
		int rowcount =sh.getLastRowNum();       //row count
		
		for(int i=2;i<=rowcount;i++) {
			
			String Firstname =sh.getRow(i).getCell(0).getStringCellValue();
			String Lastname =sh.getRow(i).getCell(1).getStringCellValue();
			String EmailId =sh.getRow(i).getCell(1).getStringCellValue();
			String ContactNumber =sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("Firstname" + Firstname);
			System.out.println("Lastname" + Lastname);
			System.out.println("EmailId" + EmailId );
			System.out.println("ContactNumber" + ContactNumber);
			

			driver.navigate().refresh();
			// driver.get("https://practicetestautomation.com/practice-test-login/");
			Thread.sleep(4000);

		// driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys(username);
	    // driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
	    // Thread.sleep(4000);
	     
	    // driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
			
			
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			wait.until(ExpectedConditions.visibilityOf(fname)).sendKeys(Firstname);
			wait.until(ExpectedConditions.visibilityOf(lname)).sendKeys(Lastname);
			wait.until(ExpectedConditions.visibilityOf(email)).sendKeys(EmailId);
			wait.until(ExpectedConditions.visibilityOf(phn)).sendKeys(ContactNumber);
			wait.until(ExpectedConditions.elementToBeClickable(continuebtn)).click();
			
			
			
			
	   
	    
	    String  expected_url ="https://flight.easemytrip.com/FlightListRT/";
	    String actual_url=driver.getCurrentUrl();
	    
	    if(expected_url.equals(actual_url)) {
	    	
	    	System.out.println("login successfull");
	    	
	    	 }
	    else {
	    	System.out.println("login fail");

	  }
	    
		}
	}
	
	@Test
	public void test6(String email) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(contact1)).click();	
		wait.until(ExpectedConditions.visibilityOf(contact1)).sendKeys(email);
		wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();	
		
		
	}
	
	
	
	
	//FileInputStream f=new FileInputStream("C:\\Users\\hp\\Desktop\\selenium works\\Datadriven.xlsx");
	//XSSFWorkbook wb = new XSSFWorkbook(f);   //excel workbook
	//XSSFSheet sh=wb.getSheet("data");      //sheet details
	//int rowcount =sh.getLastRowNum();       //row count
	
	

}
