package pageObjectClasses;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AvailableFlightsPage extends BasePage{
	
	public AvailableFlightsPage(WebDriver driver)
	{
		super(driver);
	}

	
	 @FindBy(xpath="//table[@class='table']//tbody//tr//td[6]") List<WebElement> pricesList;
	 
	 public void chooseCheapestFlight()
	 {
     List<Double> prices=new ArrayList<>();
     System.out.println(pricesList.size());
	 for(int r=1;r<=pricesList.size();r++)
	 {
		 WebElement priceElement=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[6]"));
		 String priceText=priceElement.getText().replace("$", "").trim();
		 double price=Double.parseDouble(priceText);
		 prices.add(price);
		 
	 }
	 
	 //cheapest flight
	 double minPrice=Collections.min(prices);
	 System.out.println(minPrice);
	 
	 //Index of lowest price row and btn
	 
	 int cheapestIndex=prices.indexOf(minPrice)+1;
	 WebElement btn=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+cheapestIndex+"]//td[1]//input"));
	 btn.click();
	 }
	 

	  
	 
	 
}
