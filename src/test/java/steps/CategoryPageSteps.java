package steps;

import org.testng.Assert;
import pages.CategoryPage;

public class CategoryPageSteps {
    private static final CategoryPage CATEGORY_PAGE = new CategoryPage();

    public static void clickCategoryTab(String categoryName) {
        CATEGORY_PAGE.scrollToCategory(categoryName);
        CATEGORY_PAGE.clickCategoryButton(categoryName);
    }

    public static void assertCategoryScreenIsDisplayed() {
        Assert.assertTrue(CATEGORY_PAGE.isDisplayed(), "Category page is not displayed.");
    }
}
