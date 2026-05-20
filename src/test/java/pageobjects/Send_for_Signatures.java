package pageobjects;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class Send_for_Signatures extends BasePage {
	WebDriverWait wait;
    JavascriptExecutor js;
    By iframeLocator = By.xpath("//iframe[contains(@name,'vfFrameId') and @height='300' and @width='100%']");
    By iframeLocator1 = By.xpath("//iframe[contains(@name,'vfFrameId') and @title='Create Transaction']");
    By Send_Sign = By.xpath("//span[normalize-space(text())='Send For Conga Sign']");
    String url = "hhttps://nearmap--partialsb2.sandbox.lightning.force.com/lightning/r/Apttus__APTS_Agreement__c/a6Z9p0000009lNtEAI/view";
    By Create_NewR = By.xpath("//div[contains(@class,'slds-show_medium')]//button[text()='Create New Recipient']");
	
	public Send_for_Signatures(WebDriver driver) {
		super(driver);
		driver.get(url);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver;
	}
	 public void Send_for_Signatures() throws InterruptedException
	 {
		 driver.switchTo().defaultContent();
		 wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframeLocator));
		 
		 WebElement ss_button = wait.until(ExpectedConditions.elementToBeClickable(Send_Sign));
		 Thread.sleep(1000);
         js.executeScript("arguments[0].click();", ss_button);
         System.out.println("Clicked Send for Conga Sign button.");
         driver.switchTo().defaultContent();
         wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframeLocator1));
         

         WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(Create_NewR));

         js.executeScript("arguments[0].scrollIntoView(true);", createBtn);
         System.out.println("✅ Clicked Create New Recipient button.");
         Thread.sleep(1000);
         js.executeScript("arguments[0].click();", createBtn);
         driver.findElement(By.xpath("//input[@id=\"firstname\"]")).sendKeys("Samiksha");
         driver.findElement(By.xpath("//input[@id=\"lastname\"]")).sendKeys("Tiwari");
         driver.findElement(By.xpath("//input[@id=\"email\"]")).sendKeys("satiwari@conga.com");
         driver.findElement(By.xpath("//button[@class=\"slds-button slds-button_brand\"]")).click();
         driver.findElement(By.xpath("//button[@class=\"slds-button slds-button_neutral send-button\"]")).click();
         
         
	 }

}
