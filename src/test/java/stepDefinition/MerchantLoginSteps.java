package stepDefinition;

import org.testng.Assert;

import driverFactory.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.MerchantLoginPage;

public class MerchantLoginSteps {

	MerchantLoginPage log = new MerchantLoginPage(DriverManager.getDriver());

	@Given("Corzaar IMS  application is Launched")
	public void corzaar_ims_application_is_launched() {

	}

	@When("User taps the SignIn button")
	public void user_taps_the_sign_in_button() {
		log.clickSignIn();
	}

	@When("User Switches to Institute Portal")
	public void user_switches_to_institute_portal() {
		log.clickInstitute();
	}

	@When("User enters the Institute Name {string}")
	public void user_enters_the_institute_name(String string) {
		log.enterInstitutename(string);
	}

	@When("User enters mobile number {string}")
	public void user_enters_mobile_number(String string) {
		log.enterMobileNumber(string);
	}

	@When("User clicks Continue with OTP button")
	public void user_clicks_continue_with_otp_button() {
		log.clickContinuewithOtp();
	}

	@Then("User should gets to expect {string} page")
	public void user_should_gets_to_expect_page(String expect) {
		switch (expect) {
		case "empty":
			String nametext = log.EmailMessageText();
			System.out.println(nametext);
			Assert.assertTrue(log.NameMessagedisplayed());

			String mobtext = log.MobileMessageText();
			System.out.println(mobtext);
			Assert.assertTrue(log.MobileMessagedisplayed());
			break;
		case "emptymobile":
			String mobtext1 = log.MobileMessageText();
			System.out.println(mobtext1);
			Assert.assertTrue(log.MobileMessagedisplayed());
			break;
		case "emptyname":
			String nametext1 = log.EmailMessageText();
			System.out.println(nametext1);
			Assert.assertTrue(log.NameMessagedisplayed());
			break;
		case "namelength":

			String namelength = log.EmailMessageText();
			System.out.println(namelength);
			Assert.assertTrue(log.NameMessagedisplayed());
			break;
		case "numberlength":
			String numberlength = log.MobileMessageText();
			System.out.println(numberlength);
			Assert.assertTrue(log.MobileMessagedisplayed());
			break;

		}
	}

	@Then("User should navigates to the OTP page")
	public void user_should_navigates_to_the_otp_page() {
		String actual = log.SecureAccessText();
		String expected = "SECURE ACCESS";
		Assert.assertEquals(actual, expected);
	}

	@When("User enters the OTP number {string}")
	public void user_enters_the_otp_number(String string) {
		log.enterOTP(string);
	}

	@When("User clicks the Verify and Continue button")
	public void user_clicks_the_verify_and_continue_button() {
		log.clickVerifyandContinue();
	}

	@Then("User should gets to expected {string} page")
	public void user_should_gets_to_expected_page(String expectedpage) {
		switch (expectedpage) {
		case "emptyotp":
			String emptyotp = log.otpText();
			System.out.println(emptyotp);
			Assert.assertTrue(log.otpMessagedisplayed());
			break;
		case "otplength":
			String otplength = log.otpText();
			System.out.println(otplength);
			Assert.assertTrue(log.otpMessagedisplayed());
			break;
		case "specialotp":
			String specialotp = log.otpText();
			System.out.println(specialotp);
			Assert.assertTrue(log.otpMessagedisplayed());
			break;
		case "validotp":
			String expected = log.MerchantText();
			String actual = "MERCHANT / INSTITUTE";
			Assert.assertEquals(actual, expected);
		}
	}

}
