package starter.pages;

import net.thucydides.core.annotations.Step;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class TransactionsPage extends PageObject {

    private By columnHeader(int index) {
        return By.xpath("//*[@class=\"v-data-table-header\"]/tr/th[" + index + "]");
    }

    private By buttonNext() {
        return By.xpath("//*[@class=\"v-data-footer\"]/div[4]");
    }

    private By buttonBack() {
        return By.xpath("//*[@class=\"v-data-footer\"]/div[3]");
    }

    @Step("Click product column header to sort")
    public void clickButtonProduk() {
        $(columnHeader(1)).waitUntilClickable().click();
        $(columnHeader(1)).waitUntilClickable().click();
    }

    @Step("Click price column header to sort")
    public void clickButtonHarga() {
        $(columnHeader(2)).waitUntilClickable().click();
        $(columnHeader(2)).waitUntilClickable().click();
    }

    @Step("Click quantity column header to sort")
    public void clickButtonBanyaknya() {
        $(columnHeader(3)).waitUntilClickable().click();
        $(columnHeader(3)).waitUntilClickable().click();
    }

    @Step("Click sub-total column header to sort")
    public void clickButtonSubHarga() {
        $(columnHeader(4)).waitUntilClickable().click();
        $(columnHeader(4)).waitUntilClickable().click();
    }

    @Step("Click next page button")
    public void clickButtonNext() {
        $(buttonNext()).waitUntilClickable().click();
    }

    @Step("Click previous page button")
    public void clickButtonBack() {
        $(buttonBack()).waitUntilClickable().click();
    }
}
