package All_utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Web_elem_adv_search {
	WebDriver driver;
	
	@FindBy(id="s0-1-19-4[0]-7[1]-_in_kw") WebElement hover_element_1;
	@FindBy(xpath="//*[@id=\\\"s0-1-4-9-10-0-dialog\\\"]/div/ul/li[8]/a") WebElement hover_element_2;
	
	
	Web_elem_adv_search(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
		
	}
	

}
