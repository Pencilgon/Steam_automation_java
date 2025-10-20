package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class GenresPage extends Form {
    private static final By PAGE_HEADER_LOCATOR = By.xpath("//h1[text()='Steam Store Site Map']");
    private static final String CATEGORY_LOCATOR_TEMPLATE = "//a[contains(@href, '/category/%s')]";

    public GenresPage() {
        super(PAGE_HEADER_LOCATOR, "Category Flyout Menu");
    }

    private By getCategoryLocator(String categoryName) {
        return By.xpath(String.format(CATEGORY_LOCATOR_TEMPLATE, categoryName.toLowerCase()));
    }

    private IButton getCategoryButton(String categoryName) {
        return getElementFactory().getButton(
                getCategoryLocator(categoryName),
                String.format("%s Category Button", categoryName)
        );
    }

    public void clickCategoryButton(String categoryName) {
        getCategoryButton(categoryName).clickAndWait();
    }

    public boolean isDisplayed() {
        return state().waitForDisplayed();
    }
}
