package starter.pages;

import net.thucydides.core.annotations.Step;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

import static org.assertj.core.api.Assertions.assertThat;

public class RegisterPage extends PageObject {

    private By iconButtonLogin() {
        return By.xpath("//*[@class=\"v-toolbar__content\"]/button[2]");
    }

    private By loginPage() {
        return By.xpath("//*[@class=\"v-main\"]/div/div/div/div");
    }

    private By registerLink() {
        return By.xpath("//*[@class=\"v-card__text\"]/div/a");
    }

    private By registerPage() {
        return By.xpath("//*[@class=\"v-main__wrap\"]/div/div/div");
    }

    private By nameFieldRegister() {
        return By.xpath("//label[contains(text(),'Nama Lengkap')]/following-sibling::input");
    }

    private By emailFieldRegister() {
        return By.xpath("//label[contains(text(),'Email')]/following-sibling::input");
    }

    private By passwordFieldRegister() {
        return By.xpath("//label[contains(text(),'Password')]/following-sibling::input");
    }

    private By buttonRegister() {
        return By.xpath("//*[@class=\"text-center\"]/button");
    }

    private By errorAlert() {
        return By.xpath("//*[@class=\"v-alert__wrapper\"]/div");
    }

    @Step("Open home page")
    public void openPage() {
        open();
    }

    @Step("Click icon login")
    public void clickIconLogin() {
        $(iconButtonLogin()).waitUntilClickable().click();
    }

    @Step("Validate on login page")
    public void validateOnLoginPage() {
        $(loginPage()).waitUntilVisible();
        assertThat($(loginPage()).isVisible())
                .as("Login page should be visible")
                .isTrue();
    }

    @Step("Click button register to navigate to register page")
    public void clickButtonRegisterToPageRegister() {
        $(registerLink()).waitUntilClickable().click();
    }

    @Step("Validate on register page")
    public void validateOnRegisterPage() {
        $(registerPage()).waitUntilVisible();
        assertThat($(registerPage()).isVisible())
                .as("Register page should be visible")
                .isTrue();
    }

    @Step("Input name register: {0}")
    public void inputNameRegister(String namaRegister) {
        $(nameFieldRegister()).waitUntilVisible().type(namaRegister);
    }

    @Step("Input email register: {0}")
    public void inputEmailRegister(String emailRegister) {
        $(emailFieldRegister()).waitUntilVisible().type(emailRegister);
    }

    @Step("Input password register")
    public void inputPasswordRegister(String passwordRegister) {
        $(passwordFieldRegister()).waitUntilVisible().type(passwordRegister);
    }

    @Step("Click button register")
    public void clickButtonRegisterToLoginPage() {
        $(buttonRegister()).waitUntilClickable().click();
    }

    @Step("Validate error alert is displayed")
    public void validateErrorDisplay() {
        $(errorAlert()).waitUntilVisible();
        assertThat($(errorAlert()).isVisible())
                .as("Error alert should be displayed")
                .isTrue();
    }

    @Step("Validate error name message equals: {0}")
    public void validateEqualErrorName(String expectedError) {
        $(errorAlert()).waitUntilVisible();
        String actualText = $(errorAlert()).getText();
        assertThat(actualText)
                .as("Error message for invalid name")
                .isEqualToIgnoringCase(expectedError);
    }

    @Step("Validate error email message equals: {0}")
    public void validateEqualErrorEmail(String expectedError) {
        $(errorAlert()).waitUntilVisible();
        String actualText = $(errorAlert()).getText();
        assertThat(actualText)
                .as("Error message for invalid email")
                .isEqualToIgnoringCase(expectedError);
    }
}
