package practice;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class FlipPractice {
	WebDriver driver;

	@Test(groups = "smoke")
	public void setuptest() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
	}

	@Test(groups = "regression", dependsOnMethods = "setuptest")
	public void getProduct() throws InterruptedException {
		WebElement searchbar = driver.findElement(By.id("twotabsearchtextbox"));
		searchbar.sendKeys("iphone", Keys.ENTER);
		Thread.sleep(5000);
		List<WebElement> elements = driver.findElements(By.xpath(("(//div[@data-cy='title-recipe'])")));
		int listsize = elements.size();
		System.out.println(listsize);
		Thread.sleep(5000);
		if (listsize != 0) {
			for (WebElement list_of_elements : elements) {
				String list_of_element = list_of_elements.getText().trim();
				if (list_of_element.equalsIgnoreCase("Apple iPhone 13 (128GB) - Midnight")) {
					list_of_elements.click();
					System.out.println(driver.getTitle());
					break;

				}
			}
		} else {
			System.out.println("product not found");
		}
	}

	@Test(groups = "smoke", dependsOnGroups = { "smoke" })

	public void teardownTest() {
		driver.quit();

	}

}

// elements.get(4).click();

// WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

// wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h2[@aria-label='Sponsored
// Ad - Apple iPhone 15 (128 GB) - Black']"))).click();
// driver.findElement(By.xpath("//div[normalize-space()='Apple iPhone 15 (Black,
// 256 GB)']")).click();
