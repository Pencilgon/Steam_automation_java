package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class CategoryDropdown extends Form {
    private static final By VIEW_ALL_GENRES_AND_THEMES_BUTTON_LOCATOR = By.xpath("//a[text()='View all genres & themes']");
    private final IButton viewAllGenresAndThemesButton = getElementFactory().getButton(VIEW_ALL_GENRES_AND_THEMES_BUTTON_LOCATOR, "View All Genres And Themes Button");

    public CategoryDropdown() {
        super(VIEW_ALL_GENRES_AND_THEMES_BUTTON_LOCATOR, "Category Flyout Menu");
    }

    public void clickViewAllGenresAndThemesButton() {
        viewAllGenresAndThemesButton.clickAndWait();
    }

    public boolean isDisplayed() {
        return state().waitForDisplayed();
    }
}
