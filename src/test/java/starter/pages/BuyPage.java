package starter.pages;

import net.thucydides.core.annotations.Step;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

import static org.assertj.core.api.Assertions.assertThat;

public class BuyPage extends PageObject {

    private By buttonItemsOne() {
        return By.xpath("//*[@class=\"row align-stretch\"]/div[7]/div/div[3]/div[2]/button[2]");
    }

    private By buttonItemsTwo() {
        return By.xpath("//*[@class=\"row align-stretch\"]/div[13]/div/div[3]/div[2]/button[2]");
    }

    private By buttonItemsThree() {
        return By.xpath("//*[@class=\"row align-stretch\"]/div[17]/div/div[3]/div[2]/button[2]");
    }

    private By buttonSearch() {
        return By.xpath("//*[@class=\"v-select__slot\"]/div[3]/div/i");
    }

    private By categoryOption() {
        return By.xpath("//*[@class=\"v-list-item v-list-item--link theme--light\"][4]/div/div");
    }

    private By pageCategory() {
        return By.xpath("//*[@class=\"v-alert__wrapper\"]/div");
    }

    private By buttonShoppingCart() {
        return By.xpath("//*[@class=\"v-toolbar__content\"]/button");
    }

    private By pageOrder() {
        return By.xpath("//*[@class=\"v-main__wrap\"]/div/div/div/div");
    }

    @Step("Click buy button for item 1")
    public void clickButtonBuyItemsOne() {
        $(buttonItemsOne()).waitUntilClickable().click();
    }

    @Step("Click buy button for item 2")
    public void clickButtonBuyItemsTwo() {
        $(buttonItemsTwo()).waitUntilClickable().click();
    }

    @Step("Click buy button for item 3")
    public void clickButtonBuyItemsThree() {
        $(buttonItemsThree()).waitUntilClickable().click();
    }

    @Step("Click search/category button")
    public void clickButtonSearch() {
        $(buttonSearch()).waitUntilClickable().click();
    }

    @Step("Select category option")
    public void searchCategory() {
        $(categoryOption()).waitUntilClickable().click();
    }

    @Step("Validate category page is displayed")
    public void validatePageCategory() {
        $(pageCategory()).waitUntilVisible();
        assertThat($(pageCategory()).isVisible())
                .as("Category page should be displayed")
                .isTrue();
    }

    @Step("Click shopping cart icon")
    public void clickIconShoppingCart() {
        $(buttonShoppingCart()).waitUntilClickable().click();
    }

    @Step("Validate order page is displayed")
    public void validateOnPageOrder() {
        $(pageOrder()).waitUntilVisible();
        assertThat($(pageOrder()).isVisible())
                .as("Order page should be displayed")
                .isTrue();
    }
}
