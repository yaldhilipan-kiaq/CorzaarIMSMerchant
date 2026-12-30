package pages;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import utilities.ElementUtils;

public class CouponCreatePage {
	private ElementUtils utils;

	private By Coupons = AppiumBy.androidUIAutomator("new UiSelector().text(\"Coupons\")");
	private By NewCoupon = AppiumBy.androidUIAutomator("new UiSelector().text(\"New coupon\")");

	private By CouponCode = AppiumBy
			.xpath("//android.widget.TextView[@text='Code']//following-sibling::android.widget.EditText[1]");
	private By CouponDescription = AppiumBy
			.xpath("//android.widget.TextView[@text='Description']//following-sibling::android.widget.EditText[1]");
	private By CouponDiscount = AppiumBy.xpath(
			"//android.widget.TextView[@text='Discount percent']//following-sibling::android.widget.EditText[1]");
	private By RestrictTo = AppiumBy.androidUIAutomator("new UiSelector().text(\"All courses\")");
	private By SubmitForAdmin = AppiumBy.androidUIAutomator("new UiSelector().text(\"Submit for admin approval\")");

	public CouponCreatePage(AppiumDriver driver) {
		this.utils = new ElementUtils(driver);
	}

	public void enterCouponCode(String string) {
		utils.sendKeys(CouponCode, string);
	}

	public void enterCouponDescription(String string) {
		utils.sendKeys(CouponDescription, string);
	}

	public void enterCouponDiscount(String string) {
		utils.sendKeys(CouponDiscount, string);
	}

	public void clickCouponsModule() {
		utils.click(Coupons);
	}

	public void clickNewCoupon() {
		utils.click(NewCoupon);
	}

	public void clickRestrictTo() {
		utils.click(RestrictTo);
	}

	public void clickSubmit() {
		utils.click(SubmitForAdmin);
	}

//	public String Text() {
//		return utils.getText();
//	}

}
