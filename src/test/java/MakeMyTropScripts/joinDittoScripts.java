package MakeMyTropScripts;

import org.testng.annotations.Test;

import Base.BaseClassJoinDitto;
import PageObjectModel.Ditto.TellUsYouAboutPage;
import PageObjectModel.Ditto.healthInsuranceDitto;
import PageObjectModel.Ditto.joinDittoPage;
import PageObjectModel.Ditto.policyCalculation;

public class joinDittoScripts extends BaseClassJoinDitto{
	
	@Test
	
	public void checkTotalPremium() throws Throwable {
		joinDittoPage jD=new joinDittoPage(driver);
		jD.ditto();
		
		healthInsuranceDitto hD=new healthInsuranceDitto(driver);
		hD.healthInsDitto();
		
		TellUsYouAboutPage tA=new TellUsYouAboutPage(driver);
		tA.fillAboutPage();
		
		policyCalculation pC=new policyCalculation(driver);
		pC.printSumOfPolicy();
		
		pC.comapreTheSums();
	}

}
