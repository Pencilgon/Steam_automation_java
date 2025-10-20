package steps;

import org.testng.Assert;
import pages.MainPage;

public class MainPageSteps {
    private static final MainPage MAIN_PAGE = new MainPage();

    public static void clickCategoriesButton() {
        MAIN_PAGE.clickCategoriesButton();
    }

    public static void clickDownloadSteamButton() {
        MAIN_PAGE.clickDownloadSteamButton();
    }

    public static void assertMainScreenIsDisplayed() {
        Assert.assertTrue(MAIN_PAGE.isMainScreenIsDisplayed(), "Main page is not displayed");
    }
}
