package All_tests;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Ebay_test {
	WebDriver driver;

	@BeforeClass
	public void Before_class() {
		System.out.println("This class is used to test the Ebay Website");
	}

	@AfterClass
	public void After_class() {
		System.out.println("Ebay-site tests execution done...!");
	}

	@BeforeMethod
	public void setup() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
        driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}

	@Test
	public void Search_Test() throws InterruptedException {

		WebElement searchbox = driver.findElement(By.id("gh-ac"));
		searchbox.sendKeys("Toys");
		driver.findElement(By.id("gh-search-btn")).click();
		String actualurl = driver.getCurrentUrl();
		System.out.println("Actual URL: " + actualurl);
		Assert.assertTrue(actualurl.toLowerCase().contains("toys"), "URL should contain 'toys'");
		
	}

	

    
	@AfterMethod(alwaysRun = true)
	public void closedriver() {
	    driver.close();
	}

}
