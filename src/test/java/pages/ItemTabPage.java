package pages;

import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import models.GameData;
import org.openqa.selenium.By;

import java.util.Comparator;
import java.util.List;

public class ItemTabPage extends Form {
    private static final By SECTION_LOCATOR = By.id("SaleSection_13268");
    private static final By CARD_LOCATOR = By.xpath("//div[contains(@class,'v9uRg57bwOaPsvAnkXESO')]");
    private static final By DISCOUNT_LABEL_IN_CARD = By.xpath(".//div[@class='cnkoFkzVCby40gJ0jGGS4']");
    private static final By TITLE_LABEL_IN_CARD = By.xpath(".//div[contains(@class,'StoreSaleWidgetTitle')]");
    private static final String TITLE_LINK_XPATH_TEMPLATE = "//div[contains(@class,'StoreSaleWidgetTitle') and text()=\"%s\"]";

    public ItemTabPage(String itemName) {
        super(SECTION_LOCATOR, itemName + "Page");
        getElementFactory()
                .getLabel(CARD_LOCATOR, "Game Card Placeholder")
                .state().waitForDisplayed();
    }

    private List<ILabel> getAllGameCards() {
        return getElementFactory().findElements(CARD_LOCATOR, ElementType.LABEL);
    }

    private ILabel getTitleLabelInCard(ILabel card) {
        return card.findChildElement(TITLE_LABEL_IN_CARD, ElementType.LABEL);
    }

    private List<ILabel> getDiscountLabelsInCard(ILabel card) {
        return card.findChildElements(DISCOUNT_LABEL_IN_CARD, ElementType.LABEL);
    }

    public boolean isDisplayed() {
        return state().waitForDisplayed();
    }

    public GameData clickGameWithMaxDiscountAndGetData() {
        List<ILabel> cards = getAllGameCards();
        ILabel bestCard = cards.stream()
                .max(Comparator.comparingInt(this::getDiscountFromCard))
                .orElseThrow(() -> new IllegalStateException("No discounted games found"));
        String title = getTitleFromCard(bestCard);
        int discount = getDiscountFromCard(bestCard);
        getGameTitleLink(title).clickAndWait();
        getGameTitleLink(title).clickAndWait();
        return new GameData(title, discount);
    }

    private String getTitleFromCard(ILabel card) {
        return getTitleLabelInCard(card).getText().trim();
    }

    private int getDiscountFromCard(ILabel card) {
        return getDiscountLabelsInCard(card).stream()
                .map(el -> el.getText().replaceAll("[^\\d]", ""))
                .filter(s -> !s.isEmpty())
                .mapToInt(Integer::parseInt)
                .findFirst()
                .orElse(0);
    }

    private ILink getGameTitleLink(String gameTitle) {
        By gameLink = By.xpath(String.format(TITLE_LINK_XPATH_TEMPLATE, gameTitle));
        return getElementFactory().getLink(gameLink, "Game Title Link", ElementState.EXISTS_IN_ANY_STATE);
    }
}
