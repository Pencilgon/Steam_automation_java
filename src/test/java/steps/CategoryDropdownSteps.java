package steps;

import org.testng.Assert;
import pages.CategoryDropdown;

public class CategoryDropdownSteps {
    private static final CategoryDropdown CATEGORY_FLYOUT_MENU_PAGE = new CategoryDropdown();

    public static void clickViewAllGenresAndThemesButton() {
        CATEGORY_FLYOUT_MENU_PAGE.clickViewAllGenresAndThemesButton();
    }

    public static void assertFlyoutMenuIsDisplayed() {
        Assert.assertTrue(CATEGORY_FLYOUT_MENU_PAGE.isDisplayed(), "Category Dropdown is not displayed.");
    }
}
