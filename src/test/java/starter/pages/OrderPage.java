package starter.pages;

import net.thucydides.core.annotations.Step;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

import static org.assertj.core.api.Assertions.assertThat;

public class OrderPage extends PageObject {

    private By buttonAddItemsOne() {
        return By.xpath("//*[@class=\"v-card__text\"]/div[1]/div[2]/button[2]");
    }

    private By buttonReduceItemsOne() {
        return By.xpath("//*[@class=\"v-card__text\"]/div[1]/div[2]/button[1]");
    }

    private By buttonAddItemsTwo() {
        return By.xpath("//*[@class=\"v-card__text\"]/div[2]/div[2]/button[2]");
    }

    private By buttonReduceItemsTwo() {
        return By.xpath("//*[@class=\"v-card__text\"]/div[2]/div[2]/button[1]");
    }

    private By buttonAddItemsThree() {
        return By.xpath("//*[@class=\"v-card__text\"]/div[3]/div[2]/button[2]");
    }

    private By buttonReduceItemsThree() {
        return By.xpath("//*[@class=\"v-card__text\"]/div[3]/div[2]/button[1]");
    }

    private By buttonBayar() {
        return By.xpath("//*[@class=\"text-right mt-3\"]/button");
    }

    private By pageTransaction() {
        return By.xpath("//*[@class=\"container\"]/div/div");
    }

    private By pageOrderEmpty() {
        return By.xpath("//*[@class=\"v-main__wrap\"]/div/div/div/div");
    }

    @Step("Click add button for item 1")
    public void clickButtonAddItemsOne() {
        $(buttonAddItemsOne()).waitUntilClickable().click();
    }

    @Step("Click reduce button for item 1")
    public void clickButtonReduceItemsOne() {
        $(buttonReduceItemsOne()).waitUntilClickable().click();
    }

    @Step("Click add button for item 2")
    public void clickButtonAddItemsTwo() {
        $(buttonAddItemsTwo()).waitUntilClickable().click();
    }

    @Step("Click reduce button for item 2")
    public void clickButtonReduceItemsTwo() {
        $(buttonReduceItemsTwo()).waitUntilClickable().click();
    }

    @Step("Click add button for item 3")
    public void clickButtonAddItemsThree() {
        $(buttonAddItemsThree()).waitUntilClickable().click();
    }

    @Step("Click reduce button for item 3")
    public void clickButtonReduceItemsThree() {
        $(buttonReduceItemsThree()).waitUntilClickable().click();
    }

    @Step("Click button bayar/pay")
    public void clickButtonBayar() {
        $(buttonBayar()).waitUntilClickable().click();
    }

    @Step("Validate transaction page is displayed")
    public void validatePageTransaction() {
        $(pageTransaction()).waitUntilVisible();
        assertThat($(pageTransaction()).isVisible())
                .as("Transaction page should be displayed")
                .isTrue();
    }

    @Step("Validate order page is empty")
    public void validatePageOrderIsEmpty() {
        $(pageOrderEmpty()).waitUntilVisible();
        assertThat($(pageOrderEmpty()).isVisible())
                .as("Order page should show empty state")
                .isTrue();
    }
}
