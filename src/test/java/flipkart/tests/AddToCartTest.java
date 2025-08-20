package flipkart.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageobjectmodel.CartPage;
import pageobjectmodel.Homepage;
import pageobjectmodel.SearchResultPage;



public class AddToCartTest {
  WebDriver driver;
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
	}
	@Test
	public void verify_endtoend_test() throws InterruptedException {
		Homepage hp = new Homepage(driver);
		hp.searchForProduct("Samsung Mobile");
		SearchResultPage sr = new SearchResultPage(driver);
		sr.setlowprice();
		sr.sethighprice();
		sr.clickRatingRadioButton();
		sr.clickOnThePhone();
		sr.clickButton();
		CartPage cp = new CartPage(driver);
		String productname="Samsung Galaxy M14 4G (Arctic Blue, 64 GB)";
		String productprice ="9,490";
		String expectedproductname=cp.cartproductValidation();
		//String expectedprice=cp.priceValidation();

		
		cp.cartproductValidation();
		Assert.assertEquals(productname, expectedproductname);
		//cp.priceValidation();
		//Assert.assertEquals(productname,);
		Assert.assertTrue(cp.verifyQuantity(),"Quantity is not 1 in the cart!");
	}
	
	
	//@AfterMethod
	public void teardown() {
		driver.quit();
	}

}
