package tests;

import models.GameData;
import org.testng.annotations.Test;
import steps.*;
import utils.SettingsTestData;

public class SteamDiscountedGamePriceTest extends BaseTest {
    private final static String CATEGORY_NAME = SettingsTestData.getNavigationData().getCategoryName();
    private final static String ITEM_TAB_NAME = SettingsTestData.getNavigationData().getTabName();

    @Test
    public void testGameWithMaxDiscountHasCorrectDetails() {
        MainPageSteps.assertMainScreenIsDisplayed();
        MainPageSteps.clickCategoriesButton();
        CategoryDropdownSteps.assertFlyoutMenuIsDisplayed();
        CategoryDropdownSteps.clickViewAllGenresAndThemesButton();
        GenresPageSteps.clickCategory(CATEGORY_NAME);
        CategoryPageSteps.assertCategoryScreenIsDisplayed();
        CategoryPageSteps.clickCategoryTab(ITEM_TAB_NAME);
        ItemTabPageSteps.assertItemTabScreenIsDisplayed();
        GameData expectedGameData = ItemTabPageSteps.clickGameWithMaxDiscount();
        AgeValidationPageSteps.handleAgeValidationIfPresent();
        GamePageSteps.assertGameScreenIsDisplayed();
        GamePageSteps.verifyGameDetails(expectedGameData);
    }
}
