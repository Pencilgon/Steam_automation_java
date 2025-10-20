package steps;

import models.GameData;
import org.testng.Assert;
import pages.GamePage;

public class GamePageSteps {
    private static final GamePage GAME_PAGE = new GamePage();

    public static void verifyGameDetails(GameData expected) {
        String actualTitle = GAME_PAGE.getGameTitleText();
        String discountText = GAME_PAGE.getGameDiscountText();
        int actualDiscount = parseDiscount(discountText);
        Assert.assertEquals(actualTitle, expected.getTitle(), "Game title mismatch.");
        Assert.assertEquals(actualDiscount, expected.getDiscount(), "Game discount mismatch.");
    }

    private static int parseDiscount(String discountText) {
        try {
            return Integer.parseInt(discountText.replaceAll("\\D", ""));
        } catch (NumberFormatException e) {
            throw new AssertionError("Failed to parse discount from: " + discountText, e);
        }
    }

    public static void assertGameScreenIsDisplayed() {
        Assert.assertTrue(GAME_PAGE.isDisplayed(), "Game page is not displayed.");
    }
}
