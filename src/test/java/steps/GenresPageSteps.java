package steps;

import org.testng.Assert;
import pages.GenresPage;

public class GenresPageSteps {
    private static final GenresPage GENRES_PAGE = new GenresPage();

    public static void clickCategory(String categoryName) {
        GENRES_PAGE.clickCategoryButton(categoryName);
    }

    public static void assertFlyoutMenuIsDisplayed() {
        Assert.assertTrue(GENRES_PAGE.isDisplayed(), "Genres page is not displayed.");
    }
}
