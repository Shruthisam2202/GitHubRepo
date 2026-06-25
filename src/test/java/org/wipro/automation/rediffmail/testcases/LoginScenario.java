package org.wipro.automation.rediffmail.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.rediffmail.base.InitiateBrowser;
import org.wipro.automation.rediffmail.pages.LoginPage;
import org.wipro.automation.rediffmail.pages.LoginPage_PageFactory;

public class LoginScenario extends InitiateBrowser
{

	@Test
	public void tc001_login_validation_valid_Credentials() throws Exception
	{
	//	LoginPage login = new LoginPage(driver);
		LoginPage_PageFactory login = new LoginPage_PageFactory(driver);
		
		login.enter_username_textbox("standard_user"); //John1-username , pass1234- password for rediff
		login.enter_password_textbox("secret_sauce");
		//login.click_checkbox_rememberme();
		login.click_loginbttn();
		
		//because "this.driver" is null
		
	}
	
}
