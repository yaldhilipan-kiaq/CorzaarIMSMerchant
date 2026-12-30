package pages;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import utilities.ElementUtils;

public class BatchCreatePage {
	private ElementUtils utils;

	private By Batches = AppiumBy.androidUIAutomator("new UiSelector().text(\"Batches\")");
	private By NewBatch = AppiumBy.androidUIAutomator("new UiSelector().text(\"New batch\")");
	private By Course = AppiumBy.androidUIAutomator(
			"//android.widget.TextView[@text=\"Course\"]//following-sibling::android.view.ViewGroup[1]");
	private By SelectCourse = AppiumBy.xpath("//android.view.ViewGroup//following-sibling::android.widget.TextView");
	private By SelectCourse1 = AppiumBy.xpath("new UiSelector().text(\"mobilewright\")");
	private By Schedule = AppiumBy.xpath(
			"//android.widget.TextView[contains(@text,'Schedule')]//following-sibling::android.view.ViewGroup[1]");
	private By Coordinator = AppiumBy.xpath(
			"//android.widget.TextView[contains(@text,'Coordinator')]//following-sibling::android.view.ViewGroup[1]");
	private By StartDate = AppiumBy
			.xpath("//android.widget.TextView[contains(@text,'Start')]//following-sibling::android.view.ViewGroup[1]");
	private By EndDate = AppiumBy
			.xpath("//android.widget.TextView[contains(@text,'Start')]//following-sibling::android.view.ViewGroup[2]");
	private By Seats = AppiumBy
			.xpath("//android.widget.TextView[contains(@text,'Seats')]//following-sibling::android.view.ViewGroup[1]");
	private By LiveLink = AppiumBy.androidUIAutomator("new UiSelector().text(\"https://meet.google.com/...\")");
	private By CreateBatch = AppiumBy.androidUIAutomator("new UiSelector().text(\"Create batch\")");
	private By SubmitForAdmin = AppiumBy.androidUIAutomator("new UiSelector().text(\"Submit for admin approval\")");

	public BatchCreatePage(AppiumDriver driver) {
		this.utils = new ElementUtils(driver);
	}

	public void enterSchedule(String string) {
		utils.sendKeys(Schedule, string);
	}

	public void clickBatchModule() {
		utils.click(Batches);
	}

	public void clickNewBatch() {
		utils.click(NewBatch);
	}

	public void clickCourse() {
		utils.click(Course);
	}

	public void clickSelectCourse() {
		utils.click(SelectCourse);
	}

	public void clickSelectCourse1() {
		utils.click(SelectCourse1);
	}

	public void enterCoordinator(String string) {
		utils.sendKeys(Coordinator, string);
	}

	public void enterStartdate(String string) {
		utils.sendKeys(StartDate, string);
	}

	public void enterEnddate(String string) {
		utils.sendKeys(EndDate, string);
	}

	public void enterSeats(String string) {
		utils.sendKeys(Seats, string);
	}

	public void enterLivelink(String string) {
		utils.sendKeys(LiveLink, string);
	}

	public void clickCreateBatch() {
		utils.click(CreateBatch);
	}

	public void clickSubmit() {
		utils.click(SubmitForAdmin);
	}
//	public String Text() {
//		return utils.getText();
//	}

}
