package starter.pages;

import net.thucydides.core.annotations.Step;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

import static org.assertj.core.api.Assertions.assertThat;

public class RatingPage extends PageObject {

    private By buttonDetailItemsOne() {
        return By.xpath("//*[@class=\"row align-stretch\"]/div[15]/div/div[3]/div[2]/button[1]");
    }

    private By ratingButton(int star) {
        return By.xpath("//*[@class=\"v-rating v-rating--dense\"]/button[" + star + "]");
    }

    private By ratingPageElement() {
        return By.xpath("//*[@class=\"row\"]");
    }

    @Step("Click detail button on item 1")
    public void clickButtonDetailItemsOne() {
        $(buttonDetailItemsOne()).waitUntilClickable().click();
    }

    @Step("Rate item with {0} star(s)")
    public void rateItem(int stars) {
        $(ratingButton(stars)).waitUntilClickable().click();
    }

    @Step("Rate item 1 star")
    public void rateOne() {
        rateItem(1);
    }

    @Step("Rate item 2 stars")
    public void rateTwo() {
        rateItem(2);
    }

    @Step("Rate item 3 stars")
    public void rateThree() {
        rateItem(3);
    }

    @Step("Rate item 4 stars")
    public void rateFour() {
        rateItem(4);
    }

    @Step("Rate item 5 stars")
    public void rateFive() {
        rateItem(5);
    }

    @Step("Validate rating page is displayed")
    public void validateRatingPage() {
        $(ratingPageElement()).waitUntilVisible();
        assertThat($(ratingPageElement()).isVisible())
                .as("Rating page should be displayed")
                .isTrue();
    }
}
