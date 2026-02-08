package tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import components.baseclass;

public class BankApplication extends baseclass {

	public void blankFormRegistration() {

		landingPage.clickRegisterLink();
		landingPage.clickRegisterButton();

	}

	@Test(dataProvider = "getData")
	public void registerUser(HashMap<String, String> input) {
		landingPage.clickRegisterLink();
		landingPage.enterFirstName(input.get("firstName"));
		landingPage.enterLastName(input.get("lastName"));
		landingPage.enterAddress(input.get("address"));
		landingPage.enterCity(input.get("city"));
		landingPage.enterState(input.get("state"));
		landingPage.enterZipCode(input.get("zip"));
		landingPage.enterPhoneNumber(input.get("phone"));
		landingPage.enterSSN(input.get("ssn"));

		String userName = input.get("username") + System.currentTimeMillis();

		landingPage.enterUsername(userName);
		landingPage.enterPassword(input.get("password"));
		landingPage.enterConfirmPassword(input.get("password"));
		landingPage.clickRegisterButton();
		String successMsg = landingPage.SucessMessage();
		//Assert.assertEquals(sucessMsg, "Your account was created successfully. You are now logged in.");
		
		Assert.assertTrue(successMsg.contains("account was created successfully"), "Registration success message mismatch"	);


		String usernameCreated = landingPage.usernameCreated(userName);
		Assert.assertEquals(usernameCreated, "Welcome " + userName);
		
		

	}

	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonData();
		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}

}
