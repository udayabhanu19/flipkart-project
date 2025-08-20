package pageobjectmodel;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage extends BaseClass {

	public CartPage(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(xpath="//a[text()='Samsung Galaxy M14 4G (Arctic Blue, 64 GB)']")
	WebElement cartproduct;
	@FindBy(xpath="//div[@class='atHedL']/child::input[@class='p6sArZ']")
	WebElement quantityofprice;
	//@FindBy(xpath="//span[@class='LAlF6k re6bBo']")
	//WebElement cartproductprice;
	
	public String cartproductValidation() {
		wait.until(ExpectedConditions.visibilityOf(cartproduct));
		
		String productname=cartproduct.getText().trim();
		return productname;
	}
	/*public String priceValidation() {
		String productprice= cartproductprice.getText();
		return productprice;
	}*/
	public boolean verifyQuantity() {
		wait.until(ExpectedConditions.visibilityOf(quantityofprice));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)",quantityofprice);
		String quantity=quantityofprice.getText();
		if(quantity.contains("1")) {
			return true;
		}
		return false;
		
		
	}

}
