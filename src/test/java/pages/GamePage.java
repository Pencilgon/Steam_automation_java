package pages;

import aquality.selenium.forms.Form;
import aquality.selenium.elements.interfaces.ILabel;
import org.openqa.selenium.By;

public class GamePage extends Form {
    private static final By TITLE_LOCATOR = By.id("appHubAppName");
    private static final By DISCOUNT_LOCATOR = By.xpath("//div[@class='discount_pct']");
    private final ILabel gameTitleLabel = getElementFactory().getLabel(TITLE_LOCATOR, "Game Title");
    private final ILabel gameDiscountLabel = getElementFactory().getLabel(DISCOUNT_LOCATOR, "Game Discount");

    public GamePage() {
        super(TITLE_LOCATOR, "Game Page");
    }

    public String getGameTitleText() {
        return gameTitleLabel.getText().trim();
    }

    public String getGameDiscountText() {
        return gameDiscountLabel.getText();
    }

    public boolean isDisplayed() {
        return state().waitForDisplayed();
    }
}
