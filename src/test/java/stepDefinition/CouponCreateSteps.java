package stepDefinition;

import driverFactory.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CouponCreatePage;
import pages.MerchantLoginPage;

public class CouponCreateSteps {
	CouponCreatePage coupon = new CouponCreatePage(DriverManager.getDriver());
	MerchantLoginPage log = new MerchantLoginPage(DriverManager.getDriver());

	@Given("User taps Coupons module")
	public void user_taps_coupons_module() {
		coupon.clickCouponsModule();
	}

	@When("User taps New coupon button")
	public void user_taps_new_coupon_button() {
		coupon.clickNewCoupon();
	}

	@When("User enters the {string} for the coupon")
	public void user_enters_the_for_the_coupon(String string) {
		coupon.enterCouponCode(string);
	}

	@When("user enters {string} of the coupon")
	public void user_enters_of_the_coupon(String string) {
		coupon.enterCouponDescription(string);
	}

	@When("User taps the {string} discount percent for coupon")
	public void user_taps_the_discount_percent_for_coupon(String string) {
		coupon.enterCouponDiscount(string);
	}

	@When("User Set the {string} coupons apply only to")
	public void user_set_the_coupons_apply_only_to(String string) {
		coupon.clickRestrictTo();
	}

	@Then("User taps submit for admin review button for coupon approval")
	public void user_taps_submit_for_admin_review_button_for_coupon_approval() {
		coupon.clickSubmit();
	}

}
