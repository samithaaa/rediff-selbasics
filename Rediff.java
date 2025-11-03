package org.ictkerala.rediff;

import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Rediff {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
//		WebElement name=driver.findElement(By.name("nameba4efb46")); error
//		name.sendKeys("Sam");
		
//		WebElement uname=driver.findElement(By.cssSelector("input[placeholder='Enter your full name']"));
		WebElement uname=driver.findElement(By.cssSelector("input[name^='name']"));
		//css wildcard ^ starts with, $ ends with * contains
		uname.sendKeys("Sam");
		
		//DropDown
		Select newobj=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Day')]")));
		newobj.selectByVisibleText("15");
		
		Select month=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Month')]")));
		month.selectByVisibleText("JUN");
		
		Select year=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Year')]")));
		year.selectByVisibleText("2002");
		
		WebElement email=driver.findElement(By.cssSelector("input[placeholder='Enter Rediffmail ID']"));
		email.sendKeys("sam123");
		
		WebElement pass=driver.findElement(By.cssSelector("input[placeholder='Enter password']"));
		pass.sendKeys("Sam@12345");
		
		WebElement retype=driver.findElement(By.cssSelector("input[placeholder='Retype password']"));
		retype.sendKeys("Sam@12345");
		
		WebElement male=driver.findElement(By.cssSelector("input[value='m']"));
		male.click();
		
		WebElement female=driver.findElement(By.cssSelector("input[value='f']"));
		female.click();
		
		Select country =new Select(driver.findElement(By.id("country")));
		country.selectByVisibleText("China");
		
		WebElement recmail=driver.findElement(By.cssSelector("input[placeholder='Enter recovery email']"));
		recmail.sendKeys("admin");
		
		WebElement mobile=driver.findElement(By.id("mobno"));
		mobile.sendKeys("8790456321");
		
		WebElement captcha=driver.findElement(By.cssSelector("input[placeholder='Enter Captcha']"));
		captcha.sendKeys("NEQN");
		
		
		
		
		
		
		
	}

}
