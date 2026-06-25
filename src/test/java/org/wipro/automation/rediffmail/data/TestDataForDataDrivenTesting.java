package org.wipro.automation.rediffmail.data;

import org.testng.annotations.DataProvider;

public class TestDataForDataDrivenTesting {
	@DataProvider(name="login")
	public Object[][] login_data() {
		// String data1="John";
		// Object[] data2= {"John1","pass1234"};
		Object[][] data3 = {{"john1", "john1234"},{"David", "Pass1234"},{"Erica", "pass443"}};
		return data3;
	}
	@DataProvider(name="register")
	public Object[][] register_data() {
		
		Object[][] data = {{"John","JohnMerina","05"},{"Kayla","Kayla123ForYou.com","06"},{"Meena","RoyMeena123.com","09"}};
		return data;
	}
}
