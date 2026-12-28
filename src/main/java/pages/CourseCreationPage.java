package pages;

import org.openqa.selenium.By;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import utilities.ElementUtils;

public class CourseCreationPage {
	private ElementUtils utils;
	private By Signout = AppiumBy.androidUIAutomator("new UiSelector().text(\"Yes, sign out\")");
	private By CourseCreate = AppiumBy.androidUIAutomator("new UiSelector().text(\"Create a course\")");
	private By AddCourse = AppiumBy.androidUIAutomator("new UiSelector().text(\"Add course\")");
	private By Title = AppiumBy.androidUIAutomator("new UiSelector().text(\"e.g. Advanced Excel\")");
	private By Description = AppiumBy.androidUIAutomator("new UiSelector().text(\"What will students learn?\")");
	private By allCategoriesName = AppiumBy.xpath(
			"//android.widget.TextView[@text='Category']/following-sibling::android.widget.HorizontalScrollView[1]");
	private By duration = AppiumBy.androidUIAutomator("new UiSelector().text(\"8 weeks\")");
	private By Fees = AppiumBy.androidUIAutomator("new UiSelector().text(\"0 for free\")");
	private By SubmitForAdmin = AppiumBy.androidUIAutomator("new UiSelector().text(\"Submit for admin review\")");
	private By Addmodule = AppiumBy.androidUIAutomator("new UiSelector().text(\"Add Module\")");
	private By Module1Title = AppiumBy.xpath(
			"//android.widget.TextView[contains(@text,\"MODULE \")]//following-sibling::android.widget.EditText[1]");
	private By Module1Duration = AppiumBy.androidUIAutomator("new UiSelector().text(\"e.g. 2 Weeks\")");
	private By Module1Topics = AppiumBy.androidUIAutomator("new UiSelector().text(\"e.g. Introduction\")");
	private By Module1Description = AppiumBy
			.androidUIAutomator("new UiSelector().text(\"Core introductory principles.\")");
	private By AddTopics = AppiumBy.androidUIAutomator("new UiSelector().text(\"Add Topics\")");
	private By ChooseImage = AppiumBy.androidUIAutomator("new UiSelector().text(\"Choose Image\")");
	private By PrivateItems = AppiumBy
			.androidUIAutomator("new UiSelector().resourceId(\"com.google.android.documentsui:id/message\")");

	public CourseCreationPage(AppiumDriver driver) {
		this.utils = new ElementUtils(driver);
	}

	public void clickcouponsModule() {
		utils.click(CourseCreate);
	}

	public String SignOutText() {
		return utils.getText(Signout);
	}

	public void clicknewCoupon() {
		utils.click(AddCourse);
	}

	public void enterCouponCode(String string) {
		utils.sendKeys(Title, string);
	}

	public void enterCouponDescription(String string) {
		utils.sendKeys(Description, string);
	}

	public void enterDiscountPercent(String string) {
		utils.sendKeys(allCategoriesName, string);
	}

	public void enterduration(String string) {
		utils.sendKeys(duration, string);
	}

	public void enterFees(String string) {
		utils.sendKeys(Fees, string);
	}

	public void clickSubmitForAdmin() {
		utils.click(SubmitForAdmin);
	}
}
