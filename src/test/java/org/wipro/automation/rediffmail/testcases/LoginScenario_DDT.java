package org.wipro.automation.rediffmail.testcases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.automation.rediffmail.base.InitiateBrowser;
import org.wipro.automation.rediffmail.pages.LoginPage;


public class LoginScenario_DDT extends InitiateBrowser {

	@Test(dataProvider = "login")
	public void tc001_login_validation_valid_Credentials(String username, String password) throws Exception {
		
		LoginPage login = new LoginPage(driver);

		login.enter_username_textbox(username); 
		login.enter_password_textbox(password);
	
		// login.click_checkbox_rememberme();
		//login.click_loginbttn();

		

	}

	@DataProvider(name="login")
	public Object[][] login_data() {
		// String data1="John";
		// Object[] data2= {"John1","pass1234"};
		Object[][] data3 = {{"john1", "john1234"},{"David", "Pass1234"},{"Erica", "pass443"}};
		return data3;
	}

}
