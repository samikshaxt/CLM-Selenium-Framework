package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;
import utils.ConfigReader;

import pageobjects.BasePage;


public class LoginPage extends BasePage {
	String url = "https://nearmap--partialsb2.sandbox.lightning.force.com/lightning/r/Apttus_Proposal__Proposal__c/a8H9p00000035CrEAI/view";
	
	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	public void accessLoginPage()
	{
		
		driver.get(url);
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("stsalesrep@conga.com");
		driver.findElement(By.id("password")).sendKeys("Nearmap@7890");
		driver.findElement(By.id("Login")).click();
		
	
	}
}


