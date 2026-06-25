package org.wipro.automation.rediffmail.data;

import org.testng.annotations.Test;
import org.wipro.automation.rediffmail.base.InitiateBrowser;

import org.wipro.automation.rediffmail.pages.RegistrationPageRediff;

public class RediffRegistrationDDT extends InitiateBrowser {

	@Test(dataProvider = "register", dataProviderClass = TestDataForDataDrivenTesting.class)
	public void tc001_login_validation_valid_Credentials(String fullname, String email, String day) throws Exception {

		RegistrationPageRediff reg= new RegistrationPageRediff(driver);

		reg.click_register_rediffmail();
		reg.enter_fullname(fullname);
		reg.enter_email(email);

		reg.registration_clickOnDay(day);

	}

}
