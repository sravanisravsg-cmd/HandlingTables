package TestCases;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import pageObjectClasses.HomePage;

public class TC001_ChooseFlightsTest extends BaseClass{
	
	@Test
	public void test()
	{
		HomePage hp=new HomePage(driver);
		hp.selectDep(p.getProperty("departure"));
		hp.selectDes(p.getProperty("destination"));
		hp.chooseFlightBtn();
		
	}

}
