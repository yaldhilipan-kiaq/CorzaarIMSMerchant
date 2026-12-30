package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import utilities.ElementUtils;

public class MerchantLoginPage {
	private ElementUtils utils;

	private By SignIn = AppiumBy.androidUIAutomator("new UiSelector().text(\"Sign in\")");
	private By InstituteName = AppiumBy
			.xpath("//android.widget.TextView[contains(@text,'Name')]/following-sibling::android.widget.EditText[1]");
	private By emailMessage = AppiumBy
			.xpath("//android.widget.TextView[contains(@text,'Name')]/following-sibling::android.view.View[1]");
	private By mobileMessage = AppiumBy.xpath(
			"//android.widget.TextView[contains(@text,'Mobile number')]/following-sibling::android.view.View[1]");
	private By Institute = AppiumBy.androidUIAutomator("new UiSelector().text(\"Institute\")");
	private By MobileNumber = AppiumBy.xpath(
			"//android.widget.TextView[contains(@text,'Mobile number')]/following-sibling::android.widget.EditText[1]");
	private By ContinueWithOtp = AppiumBy.xpath("//android.widget.Button[contains(@content-desc,'Continue with OTP')]");
	private By SecureAccess = AppiumBy.androidUIAutomator("new UiSelector().text(\"SECURE ACCESS\")");
	private By VerificationCode = AppiumBy.xpath("//android.widget.TextView[contains(@text,'Verification code')]");
	private By OTPField = AppiumBy.xpath(
			"//android.widget.TextView[contains(@text,'Verification code')]/following-sibling::android.widget.EditText");
	private By otpMessage = AppiumBy.xpath(
			"//android.widget.TextView[contains(@text,'Verification code')]/following-sibling::android.view.View");
	private By VerifyandContinue = AppiumBy.xpath(
			"//android.widget.TextView[contains(@text,'Verification code')]/following-sibling::android.widget.Button[1]");
	private By SignOut = AppiumBy.androidUIAutomator("new UiSelector().text(\"Yes, sign out\")");
	private By Merchant = AppiumBy.androidUIAutomator("new UiSelector().text(\"MERCHANT / INSTITUTE\")");

	private By SendingOTP = AppiumBy.androidUIAutomator("new UiSelector().text(\"Sending OTP...\")");
	public MerchantLoginPage(AppiumDriver driver) {
		this.utils = new ElementUtils(driver);
	}

	public void ValidLogin() {
		utils.click(SignIn);
		utils.click(Institute);
		utils.sendKeys(InstituteName, "merchant");
		utils.sendKeys(MobileNumber, "9080479636");
		utils.click(ContinueWithOtp);
		utils.sendKeys(OTPField, "482913");
		utils.click(VerifyandContinue);
	}

	public void clickSignIn() {
		utils.click(SignIn);
	}

	public void clickInstitute() {
		utils.click(Institute);
	}

	public void enterInstitutename(String string) {
		utils.sendKeys(InstituteName, string);
	}

	public void enterMobileNumber(String string) {
		utils.sendKeys(MobileNumber, string);
	}

	public void clickContinuewithOtp() {
		utils.click(ContinueWithOtp);
	}

	public String SecureAccessText() {
		return utils.getText(SecureAccess);
	}

	public String EmailMessageText() {
		return utils.getText(emailMessage);
	}

	public String MobileMessageText() {
		return utils.getText(mobileMessage);
	}

	public String MerchantText() {
		return utils.getText(Merchant);
	}

	public String otpText() {
		return utils.getText(otpMessage);
	}

	public String VerificationCodeText() {
		return utils.getText(VerificationCode);
	}

	public void enterOTP(String string) {
		utils.sendKeys(OTPField, string);
	}

	public void clickVerifyandContinue() {
		utils.click(VerifyandContinue);
	}

	public String SignOutText() {
		return utils.getText(SignOut);
	}

	public boolean NameMessagedisplayed() {
		return utils.isDisplayed(emailMessage);

	}

	public boolean MobileMessagedisplayed() {
		return utils.isDisplayed(mobileMessage);

	}

	public boolean otpMessagedisplayed() {
		return utils.isDisplayed(otpMessage);

	}
}
