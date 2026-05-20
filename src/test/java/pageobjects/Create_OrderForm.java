package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Create_OrderForm extends BasePage {

    WebDriverWait wait;
    JavascriptExecutor js;

    By createOrderFormBtn = By.xpath("//span[normalize-space(text())='Create Order Form']");
    By spinner = By.xpath("//div[contains(@class,'spinner') or contains(@class,'overlay')]");
    public Create_OrderForm(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        js = (JavascriptExecutor) driver;
    }

    public void clickCreateOrderForm() throws InterruptedException {

        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(createOrderFormBtn));//Waits until the element is actually clickable
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
        Thread.sleep(1500); 
        js.executeScript("arguments[0].click();", button);
        

        // Handle alert popup
       
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept(); // Press OK
            System.out.println("Alert accepted successfully.");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(spinner));
            System.out.println("Loader completed successfully.");
            
         // Wait until URL contains 'Order_Form' (or adjust the keyword)
            wait.until(ExpectedConditions.urlContains("APTS_Agreement"));
         // Then assert
            String currentUrl = driver.getCurrentUrl();
            System.out.println("✅ Redirected successfully to Order Form page: " + currentUrl);
            Assert.assertTrue(currentUrl.contains("Apttus__APTS_Agreement__c"), "❌ Not redirected to Order Form page");

           } 
       }   
          

         
         

         


