package pageObjectClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage{
   
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//select[@name='fromPort']") WebElement depDrpdwn;
	@FindBy(xpath="//select[@name='toPort']") WebElement desDrpdwn;
	@FindBy(xpath="//input[@value='Find Flights']") WebElement findFlightsBtn;
	
	
	
	public void selectDep(String depPlace)
	{
		Select dep=new Select(depDrpdwn);
		dep.selectByVisibleText(depPlace);
	}
    
	public void selectDes(String desPlace)
	{
		Select dep=new Select(desDrpdwn);
		dep.selectByVisibleText(desPlace);
	}
	
	public void chooseFlightBtn() {
		findFlightsBtn.click();
	}

}
