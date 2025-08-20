package pageobjectmodel;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class SearchResultPage  extends BaseClass{

	public SearchResultPage(WebDriver driver) {
		super(driver);
	}
@FindBy(xpath="//div[@class='suthUA']//select[@class='Gn+jFg']")
WebElement lowprice;
@FindBy(xpath="//div[@class='tKgS7w']//select[@class='Gn+jFg']")
WebElement highprice;
@FindBy(xpath="//div[@title='4★ & above']//div[@class='XqNaEv']")
WebElement ratingRadioButton;
@FindBy(xpath="//*[contains(text(),'Samsung Galaxy M14 4G (Arctic Blue, 64 GB)')]/parent::div[@class='col col-7-12']/parent::div[@class='yKfJKb row']/child::div[@class='col col-5-12 BfVC2z']/descendant::div[@class='Nx9bqj _4b5DiR']")
WebElement sumsugphone;
@FindBy(xpath="//div[@class='Nx9bqj _4b5DiR']")
WebElement productprice;
@FindBy(xpath="//button[@class='QqFHMw vslbG+ In9uk2']")
WebElement addtocard;
public void setlowprice() {
	Select select = new Select(lowprice);
	select.selectByValue("10000");
	
}
public void sethighprice() {
Select select = new Select(highprice);
select.selectByValue("20000");
	
}
public void clickRatingRadioButton() throws InterruptedException {
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView(true)",ratingRadioButton);
	Thread.sleep(5000);
	ratingRadioButton.click();
}
public void clickOnThePhone() {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(sumsugphone)).click();
		    Set<String> windows=driver.getWindowHandles();
		   for(String window:windows) {
			  String title= driver.switchTo().window(window).getTitle();
			  if(title.contains("samsung")) {
				  String price = productprice.getText();
				 Assert.assertEquals(price,"₹10,498");
				break;
			  }
			  
			  }
			 
		   }
public void clickButton() {
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView(true)",addtocard);
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(addtocard)).click();
	  //addtocard.click();
}

}
