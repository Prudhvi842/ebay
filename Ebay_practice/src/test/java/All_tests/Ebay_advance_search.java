package All_tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Ebay_advance_search {
	WebDriver driver;
    @Parameters("browser")
	@BeforeMethod
	public void Open_Browser(@Optional("Chrome")String brows) throws InterruptedException {
    	if(brows.equals("Chrome"))
    	{
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
    	}
    	else if(brows.equals("FireFox"))
    	{
    		WebDriverManager.firefoxdriver().setup();
    		driver = new FirefoxDriver();
    	}
		driver.get("https://www.ebay.com/sch/ebayadvsearch");
		Thread.sleep(2000);
	}
    
	@Test(dependsOnMethods = {"hover"} , groups = {"g1","g2"})
	public void Advance_search_Test() {
		driver.findElement(By.id("_nkw")).sendKeys("3");
		WebElement element = driver.findElement(By.id("s0-1-19-4[0]-7[1]-_in_kw"));
		Select sel = new Select(element);
		sel.selectByIndex(2);
	}

	@Test(groups = {"g1","g3"})
	public void hover() {
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.linkText("My eBay"))).
		moveToElement(driver.findElement(By.xpath("//*[@id=\"s0-1-4-9-10-0-dialog\"]/div/ul/li[8]/a"))).perform();
	}
	
    @Test
    public void Search_results()
    {
    	String searchitem = "lap";
    	driver.findElement(By.id("gh-ac")).sendKeys(searchitem);
    	List<WebElement> searchresults = driver.findElements(By.cssSelector("#ebay-autocomplete"));
    	for(WebElement search : searchresults)
    	{
    		System.out.println(search.getText());
    	}
    	
    	
    }
    
    
	@AfterMethod
	public void close_Browser() {
		driver.close();
	}
}
