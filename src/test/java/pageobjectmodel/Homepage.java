package pageobjectmodel;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage extends BaseClass {
	
	public Homepage(WebDriver driver) {
		super(driver);
	}
	@FindBy(css="input[class='Pke_EE']")
	WebElement searchbar;
	public void searchForProduct(String pname) {
        Actions action = new Actions(driver);
        action.moveToElement(searchbar).click().sendKeys(pname).sendKeys(Keys.ENTER).build().perform();
	}
	
	
	
	

}
