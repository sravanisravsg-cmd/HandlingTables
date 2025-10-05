package pageObjectClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class purchaseFlightPage extends BasePage{
  
	
	public purchaseFlightPage(WebDriver driver)
	{
		super(driver);
	}
	

@FindBy(xpath="//input[@id='inputName']")  WebElement name;
@FindBy(xpath="//input[@id='address']")  WebElement address;
@FindBy(xpath="//input[@id='city']")  WebElement city;
@FindBy(xpath="//input[@id='state']")  WebElement state;
@FindBy(xpath="//input[@id='zipCode']") WebElement zipCode;
@FindBy(xpath="//select[@id='cardType']") WebElement cardType;
@FindBy(xpath="//input[@id='creditCardNumber']") WebElement creditCardNumber;
@FindBy(xpath="//input[@id='creditCardMonth']")  WebElement month;
@FindBy(xpath="//input[@id='creditCardYear']")  WebElement year;
@FindBy(xpath="//input[@id='nameOnCard']")  WebElement nameOnCard;
@FindBy(xpath="//input[@id='rememberMe']")  WebElement rememberMe;
@FindBy(xpath="//input[@value='Purchase Flight']") WebElement purchaseFlight;

	
	public void setName(String userName)
	{
		name.sendKeys(userName);
	}
	public void setAddress(String Address)
	{
		address.sendKeys(Address);
	}
	public void setCity(String City)
	{
		city.sendKeys(City);
	}
	public void setState(String State)
	{
		state.sendKeys(State);
	}
	public void setZipcode(String Zipcode)
	{
		zipCode.sendKeys(Zipcode);
	}	
	public void selectCCType(String ccType)
	{
		Select cctype=new Select(cardType);
		cctype.selectByVisibleText(ccType);
	}
	public void setccNumber(String ccnum)
	{
		creditCardNumber.sendKeys(ccnum);
	}
	public void setMonth(String ccmnth)
	{
		month.sendKeys(ccmnth);
	}
	public void setyear(String year)
	{
		month.sendKeys(year);
	}
	public void setNameOnCard(String ccname)
	{
		nameOnCard.sendKeys(ccname);
	}
	public void selectCheckBox()
	{
		rememberMe.click();
	}
	public void purchaseBtn()
	{
		purchaseFlight.click();
	}
}
