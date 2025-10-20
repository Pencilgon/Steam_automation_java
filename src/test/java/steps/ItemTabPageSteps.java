package steps;

import models.GameData;
import org.testng.Assert;
import pages.ItemTabPage;
import utils.BrowserHelper;
import utils.SettingsTestData;

import java.util.Set;

import static aquality.selenium.browser.AqualityServices.getBrowser;

public class ItemTabPageSteps {
    private static final String TAB_NAME = SettingsTestData.getNavigationData().getTabName();
    private static final ItemTabPage ITEM_TAB_PAGE = new ItemTabPage(TAB_NAME);

    public static GameData clickGameWithMaxDiscount() {
        Set<String> handlesBeforeClick = getBrowser().getDriver().getWindowHandles();
        GameData gameData = ITEM_TAB_PAGE.clickGameWithMaxDiscountAndGetData();
        BrowserHelper.switchToNewWindow(handlesBeforeClick);
        return gameData;
    }

    public static void assertItemTabScreenIsDisplayed() {
        Assert.assertTrue(ITEM_TAB_PAGE.isDisplayed(), "Item Tab page should be displayed");
    }
}
