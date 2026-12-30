package stepDefinition;

import driverFactory.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BatchCreatePage;
import pages.MerchantLoginPage;

public class BatchCreateSteps {

	BatchCreatePage batch = new BatchCreatePage(DriverManager.getDriver());
	MerchantLoginPage log = new MerchantLoginPage(DriverManager.getDriver());

	@Given("User taps Batches module")
	public void user_taps_batches_module() {
		batch.clickBatchModule();
	}

	@When("User taps New Batch button")
	public void user_taps_new_batch_button() {
		batch.clickNewBatch();
	}

	@When("User Select Course  {string} for the batch")
	public void user_select_course_for_the_batch(String string) {
		batch.clickCourse();
		batch.clickSelectCourse1();

	}

	@When("user sets  the  {string} of the batch")
	public void user_sets_the_of_the_batch(String string) {
		batch.enterSchedule(string);
	}

	@When("User enters the {string} for the batch")
	public void user_enters_the_for_the_batch(String string) {
		batch.enterCoordinator(string);
	}

	@When("User enters the {string} date of the batch")
	public void user_enters_the_date_of_the_batch(String string) {
		batch.enterStartdate(string);
	}
	@When("User enters the {string} enddate of the batch")
	public void user_enters_the_enddate_of_the_batch(String string) {
	    batch.enterEnddate(string);
	}

	@When("User sets the {string} limit for the batch")
	public void user_sets_the_limit_for_the_batch(String string) {
		batch.enterSeats(string);
	}

	@When("User enters the {string} live class link")
	public void user_enters_the_live_class_link(String string) {
		batch.enterLivelink(string);
	}

	@Then("User taps submit for admin review button for  approval")
	public void user_taps_submit_for_admin_review_button_for_approval() {
		batch.clickSubmit();
	}

}
