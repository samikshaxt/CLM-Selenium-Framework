package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.Create_OrderForm;
import pageobjects.Generate_OrderForm;
import pageobjects.LoginPage;
import pageobjects.Send_for_Signatures;

@Test
public class TC_01_Create_OrderForm {
    WebDriver driver = new ChromeDriver();

	
	public void verifyCreateOrderFormFlow() throws InterruptedException
	{
		LoginPage login = new LoginPage(driver);
		login.accessLoginPage();
		
		Create_OrderForm cof = new Create_OrderForm(driver);
		cof.clickCreateOrderForm();
	    
	    Generate_OrderForm gof = new Generate_OrderForm(driver);
	    gof.generateOrderForm();
	    
	    Send_for_Signatures sfs = new Send_for_Signatures(driver);
	    sfs.Send_for_Signatures();
	    
	}
	}
	 
		
	


