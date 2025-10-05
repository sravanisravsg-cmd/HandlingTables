package TestCases;

import org.testng.annotations.Test;

import BaseTest.BaseClass;
import pageObjectClasses.AvailableFlightsPage;
import pageObjectClasses.HomePage;

public class TC002_ChooseCheapestFlightTest extends BaseClass {
	
	@Test
	public void chooseFlight()
	{    
		HomePage hp=new HomePage(driver);
		hp.selectDep(p.getProperty("departure"));
		hp.selectDes(p.getProperty("destination"));
		hp.chooseFlightBtn();
		AvailableFlightsPage af=new AvailableFlightsPage(driver);
		 af.chooseCheapestFlight();
	}

}
