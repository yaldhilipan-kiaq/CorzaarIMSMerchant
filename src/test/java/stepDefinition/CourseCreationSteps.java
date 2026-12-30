package stepDefinition;

import org.testng.Assert;

import driverFactory.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CourseCreationPage;
import pages.MerchantLoginPage;

public class CourseCreationSteps {

	CourseCreationPage course = new CourseCreationPage(DriverManager.getDriver());
	MerchantLoginPage log = new MerchantLoginPage(DriverManager.getDriver());

	@Given("User Launch the mobile application and Login")
	public void user_launch_the_mobile_application_and_login() {
		log.ValidLogin();
	}

	@Then("Validate user is on the merchant portal")
	public void validate_user_is_on_the_merchant_portal() {
		String expected = log.MerchantText();
		String actual = "MERCHANT / INSTITUTE";
		Assert.assertEquals(actual, expected);
	}

//---------------------------------------------------------------

	@Given("User tap Create a course button")
	public void user_tap_create_a_course_button() {
		course.clickCreateACourse();
	}

	@When("User taps Add Course button")
	public void user_taps_add_course_button() {
		course.clickAddCourse();
	}

	@When("User enters the {string} of the course")
	public void user_enters_the_of_the_course(String string) {

	}

	@When("user enters {string} of the course")
	public void user_enters_of_the_course(String string) {

	}

	@When("User tapss the Add module button")
	public void user_tapss_the_add_module_button() {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("User enters the Module {string} title")
	public void user_enters_the_module_title(String string) {

	}

	@When("User enters the Module {string} duration")
	public void user_enters_the_module_duration(String string) {

	}

	@When("User enters the Module {string} topics")
	public void user_enters_the_module_topics(String string) {

	}

	@When("User enters the Module {string} description")
	public void user_enters_the_module_description(String string) {

	}

	@When("User taps the {string} for the course")
	public void user_taps_the_for_the_course(String string) {

	}

	@When("User Set the {string} for the Course")
	public void user_set_the_for_the_course(String string) {

	}

	@When("User sets the Course {string}")
	public void user_sets_the_course(String string) {

	}

	@When("User taps the Choose image button")
	public void user_taps_the_choose_image_button() {

	}

	@When("User Selects a image from the recent files")
	public void user_selects_a_image_from_the_recent_files() {

	}

	@Then("User taps submit for admin review button")
	public void user_taps_submit_for_admin_review_button() {

	}

}
