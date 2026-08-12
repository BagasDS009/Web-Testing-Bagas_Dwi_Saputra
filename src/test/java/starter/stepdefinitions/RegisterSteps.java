package starter.stepdefinitions;

import com.github.javafaker.Faker;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;
import starter.pages.RegisterPage;

public class RegisterSteps {

    @Steps
    RegisterPage registerPage;

    private final Faker faker = new Faker();

    @Given("I am on the home page")
    public void iAmOnTheHomePage() {
        registerPage.openPage();
    }

    @And("I click icon login button")
    public void iButtonIconLoginButton() {
        registerPage.clickIconLogin();
    }

    @And("I validate on login page")
    public void validateOnLoginPage() {
        registerPage.validateOnLoginPage();
    }

    @When("I click icon register to make account")
    public void iButtonRegisterToMakeAccount() {
        registerPage.clickButtonRegisterToPageRegister();
        registerPage.validateOnRegisterPage();
    }

    @And("I input nama in register")
    public void iInputNamaRegister() {
        registerPage.inputNameRegister("Bagas Dwi Saputra");
    }

    @And("I input email in register")
    public void iInputEmailInRegister() {
        registerPage.inputEmailRegister("bagasdwisaputra19@gmail.com");
    }

    @And("I input password in register")
    public void iInputPasswordRegister() {
        registerPage.inputPasswordRegister("NMklop90");
    }

    @And("I click button register")
    public void iClickButtonRegister() {
        registerPage.clickButtonRegisterToLoginPage();
        registerPage.validateOnLoginPage();
    }

    @And("I input invalid email in register")
    public void iInputEmailRegister() {
        registerPage.inputEmailRegister("08219974");
    }

    @And("I input email is already in use")
    public void iInputEmailIsAlreadyInUse() {
        registerPage.inputEmailRegister("NMklop90");
    }

    @And("I input invalid nama")
    public void iInputNamaIsAlreadyInUse() {
        registerPage.inputNameRegister(" ");
    }

    @And("I entered a successful name in the registration using faker")
    public void iEnteredASuccessfulNameInTheRegistrationUsingFaker() {
        registerPage.inputNameRegister(faker.name().firstName() + " " + faker.name().lastName());
    }

    @And("I entered a successful email in the registration using faker")
    public void iEnteredASuccessfulEmailInTheRegistrationUsingFaker() {
        registerPage.inputEmailRegister(faker.internet().emailAddress(faker.name().username()));
    }

    @And("I entered a successful password in the registration using faker")
    public void iEnteredASuccessfulPasswordInTheRegistrationUsingFaker() {
        registerPage.inputPasswordRegister(faker.internet().password(8, 14));
    }

    @Then("I am on the page login")
    public void iAmOnThePageLogin() {
        registerPage.validateOnLoginPage();
    }

    @Then("I can see error messege name {string}")
    public void iCanSeeErrorMessegeName(String errorName) {
        registerPage.validateErrorDisplay();
        registerPage.validateEqualErrorName(errorName);
    }

    @Then("I can see error messege email {string}")
    public void iCanSeeErrorMessegeEmail(String errorEmail) {
        registerPage.validateErrorDisplay();
        registerPage.validateEqualErrorEmail(errorEmail);
    }
}
