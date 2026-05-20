package pageobjects;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class Generate_OrderForm extends BasePage {
    WebDriverWait wait;
    JavascriptExecutor js;

    By generateOrderForm = By.xpath("//span[normalize-space(text())='Generate']");
    By Status = By.xpath("//lightning-formatted-text[normalize-space()='Ready for Signatures']");
    By iframeLocator = By.xpath("//iframe[contains(@name,'vfFrameId')]");
    By composerIframe = By.xpath("//iframe[@height='100%']");
    By loader = By.xpath("//div[contains(@class,'x-progress-text') and string-length(normalize-space())>0]");
    By returnAgreement = By.xpath("//div[contains(text(), 'Return to Agreement')]");
    String url = "https://nearmap--partialsb2.sandbox.lightning.force.com/lightning/r/Apttus__APTS_Agreement__c/a6Z9p0000009lNtEAI/view";
    

    public Generate_OrderForm(WebDriver driver) {
        super(driver);
        driver.get(url);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver;
    }

    public void generateOrderForm() throws InterruptedException {
        try {
            // Switch to iframe
            driver.switchTo().defaultContent();
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframeLocator)); 
            System.out.println("Switched into iframe.");

            // Click Generate
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(generateOrderForm));
            js.executeScript("arguments[0].scrollIntoView(true);", button);
            Thread.sleep(1000);
            js.executeScript("arguments[0].click();", button);
            System.out.println("Clicked Generate button.");
            driver.switchTo().defaultContent();

            // --- Wait for loader to appear and disappear ---
            WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(60));

            // --- Now wait for Return to Agreement button ---
            
            	WebElement composerFrame = wait.until(ExpectedConditions.presenceOfElementLocated(composerIframe));
            	driver.switchTo().frame(composerFrame);
            
            	try {
            		By redirectingText = By.xpath("//div[contains(text(),'Redirecting')]");
                    longWait.until(ExpectedConditions.visibilityOfElementLocated(redirectingText));
                    System.out.println("Redirecting message appeared, waiting for it to finish...");
                    longWait.until(ExpectedConditions.invisibilityOfElementLocated(redirectingText));
                    System.out.println("Redirecting completed.");
                } catch (TimeoutException e) {
                    System.out.println("Redirecting text not found; assuming redirect already finished.");
                }
            	Thread.sleep(5000);
                driver.switchTo().defaultContent();
                driver.get(url);
                System.out.println("Navigated back to Agreement page.");

            // --- Verify Status ---
            WebDriverWait verifyWait = new WebDriverWait(driver, Duration.ofSeconds(90));
            js.executeScript("window.scrollBy(0, 600);");

            WebElement status = verifyWait.until(ExpectedConditions.visibilityOfElementLocated(Status));
            String statusText = status.getText().trim();
            System.out.println("Status: " + statusText);

            if (statusText.equals("Ready for Signatures")) {
                System.out.println("Status verification successful!");
            } else {
                System.out.println("Status still '" + statusText + "', may need refresh delay.");
            }

        } catch (Exception e) {
            System.out.println("Error in generateOrderForm(): " + e.getMessage());
        }
    }
}
