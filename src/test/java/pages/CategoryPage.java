package pages;

import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import utils.BrowserHelper;

import java.time.Duration;

import static aquality.selenium.browser.AqualityServices.getBrowser;

public class CategoryPage extends Form {
    private static final Duration SCROLL_TIMEOUT = Duration.ofSeconds(10);
    private static final Duration SCROLL_POLL_INTERVAL = Duration.ofMillis(500);
    private static final By TITLE_LOCATOR = By.xpath("//div[contains(@class, 'ContentHubTitle')]");
    private static final String CATEGORY_LOCATOR_TEMPLATE = "//div[text()='%s']";

    public CategoryPage() {
        super(TITLE_LOCATOR, "Category Page");
    }

    public void clickCategoryButton(String categoryName) {
        getCategoryButton(categoryName).click();
    }

    public void scrollToCategory(String categoryName) {
        BrowserHelper.scrollToElement(
                getBrowser().getDriver(),
                getCategoryLocator(categoryName),
                SCROLL_TIMEOUT,
                SCROLL_POLL_INTERVAL
        );
    }

    public boolean isDisplayed() {
        return state().waitForDisplayed();
    }

    private By getCategoryLocator(String categoryName) {
        return By.xpath(String.format(CATEGORY_LOCATOR_TEMPLATE, categoryName));
    }

    private IButton getCategoryButton(String categoryName) {
        return getElementFactory().getButton(
                getCategoryLocator(categoryName),
                String.format("%s Category Button", categoryName),
                ElementState.DISPLAYED
        );
    }
}
