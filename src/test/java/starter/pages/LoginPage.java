package starter.pages;

import net.thucydides.core.annotations.Step;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginPage extends PageObject {

    private By emailFieldLogin() {
        return By.xpath("//label[contains(text(),'Email')]/following-sibling::input");
    }

    private By passwordFieldLogin() {
        return By.xpath("//label[contains(text(),'Password')]/following-sibling::input");
    }

    private By buttonLogin() {
        return By.xpath("//*[@class=\"text-center\"]/button");
    }

    private By loginValidation() {
        return By.xpath("//*[@class=\"v-input__control\"]");
    }

    private By errorMessage() {
        return By.xpath("//*[@class=\"v-card__text\"]/div/div/div");
    }

    private By iconUser() {
        return By.xpath("//*[@class=\"v-toolbar__content\"]/button[2]");
    }

    private By iconTransaksi() {
        return By.xpath("//*[@role=\"menu\"]/div/div[1]");
    }

    private By iconLogout() {
        return By.xpath("//*[@role=\"menu\"]/div/div[2]");
    }

    @Step("Input email login: {0}")
    public void inputEmailLogin(String emailLogin) {
        $(emailFieldLogin()).waitUntilVisible().type(emailLogin);
    }

    @Step("Input password login")
    public void inputPasswordLogin(String passwordLogin) {
        $(passwordFieldLogin()).waitUntilVisible().type(passwordLogin);
    }

    @Step("Click button login")
    public void clickButtonLogin() {
        $(buttonLogin()).waitUntilClickable().click();
    }

    @Step("Validate login successful")
    public void loginSuccessfulValidation() {
        $(loginValidation()).waitUntilVisible();
        assertThat($(loginValidation()).isVisible())
                .as("Login validation element should be visible after successful login")
                .isTrue();
    }

    @Step("Validate error message for invalid email")
    public void loginInvalidEmail() {
        $(errorMessage()).waitUntilVisible();
        assertThat($(errorMessage()).isVisible())
                .as("Error message should be displayed for invalid email")
                .isTrue();
    }

    @Step("Validate error email message equals: {0}")
    public void validateEqualErrorEmail(String expectedError) {
        $(errorMessage()).waitUntilVisible();
        String actualText = $(errorMessage()).getText();
        assertThat(actualText)
                .as("Error message for invalid email")
                .isEqualToIgnoringCase(expectedError);
    }

    @Step("Validate error message for invalid password")
    public void loginInvalidPassword() {
        $(errorMessage()).waitUntilVisible();
        assertThat($(errorMessage()).isVisible())
                .as("Error message should be displayed for invalid password")
                .isTrue();
    }

    @Step("Validate error password message equals: {0}")
    public void validateEqualErrorPassword(String expectedError) {
        $(errorMessage()).waitUntilVisible();
        String actualText = $(errorMessage()).getText();
        assertThat(actualText)
                .as("Error message for invalid password")
                .isEqualToIgnoringCase(expectedError);
    }

    @Step("Click user button")
    public void userButton() {
        $(iconUser()).waitUntilClickable().click();
    }

    @Step("Click transaksi button")
    public void transaksiButton() {
        $(iconTransaksi()).waitUntilClickable().click();
    }

    @Step("Click logout button")
    public void logoutButton() {
        $(iconLogout()).waitUntilClickable().click();
    }
}
