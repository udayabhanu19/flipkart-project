package pageobjectmodel;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {
	WebDriver driver;
	public BaseClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
	public void waitForElementToBeClickble(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void waitForVisibilityOfElemenet(WebElement ele) {
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	public void scollBar(WebElement el) {
	JavascriptExecutor js = (JavascriptExecutor)driver; 
	js.executeScript("arguments[0].scrollIntoView(true)",el);
	}
}
