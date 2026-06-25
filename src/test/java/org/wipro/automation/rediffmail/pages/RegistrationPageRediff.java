package org.wipro.automation.rediffmail.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.wipro.automation.rediffmail.utilities.ReadDataFiles;

public class RegistrationPageRediff 
{

	WebDriver driver;
	
	
	public RegistrationPageRediff(WebDriver driver)
	{
		this.driver=driver;
	}
	public void click_register_rediffmail() throws Exception
	{
		//driver.findElement(By.className(ReadDataFiles.read_element_Data("login_loginbttn_id"))).click();
		driver.findElement(By.xpath(ReadDataFiles.read_element_Data("login_rediff_mail_xpath"))).click();
	}
	

	public void enter_fullname(String fname) throws Exception
	{
		driver.findElement(By.cssSelector(ReadDataFiles.read_element_Data("registerPage_fullname_css"))).sendKeys(fname);
		System.out.println(fname);
	}
	
	public void enter_email(String mail) throws Exception
	{
		driver.findElement(By.cssSelector(ReadDataFiles.read_element_Data("registration_page_email"))).sendKeys(mail);
		System.out.println(mail);
	}
	
	public void registration_clickOnDay(String day) throws Exception
	{
		WebElement element=driver.findElement(By.cssSelector(ReadDataFiles.read_element_Data("registration_daod_day_css")));
		Select dob_day=new Select(element);
		dob_day.selectByVisibleText(day);
		System.out.println(day);
	}
	
	
	
}
