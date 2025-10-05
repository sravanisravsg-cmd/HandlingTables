package TestCases;

import org.testng.annotations.Test;

import BaseTest.BaseClass;
import pageObjectClasses.AvailableFlightsPage;
import pageObjectClasses.HomePage;
import pageObjectClasses.purchaseFlightPage;

public class TC003_purchaseFlight extends BaseClass{
	
	@Test
	public void purchaseFlight()
	{   
		//Home Page
		HomePage hp=new HomePage(driver);
		hp.selectDep(p.getProperty("departure"));
		hp.selectDes(p.getProperty("destination"));
		hp.chooseFlightBtn();
		
		//Choose Flights Page
		AvailableFlightsPage af=new AvailableFlightsPage(driver);
		 af.chooseCheapestFlight();
		 
		 //Purchase Page
		 purchaseFlightPage pf=new purchaseFlightPage(driver);
		 pf.setName("sravani");
		 pf.setAddress(("2344"));
		 pf.setCity("Hyderabad");
		 pf.setState("Telangana");
		 pf.setZipcode("50006");
		 pf.selectCCType(p.getProperty("card"));
		 pf.setccNumber("1234567890");
		 pf.setMonth("10");
		 pf.setyear("2029");
		 pf.setNameOnCard("sravani");
		 pf.selectCheckBox();
		 pf.purchaseBtn();
	}

}
