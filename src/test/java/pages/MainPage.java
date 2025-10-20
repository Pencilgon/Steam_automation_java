package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class MainPage extends Form {
    private static final By HEADER_LOCATOR = By.id("global_header");
    private static final By CATEGORIES_BUTTON_LOCATOR = By.xpath("//div[text()='Categories' or text()='Категории']");
    private static final By BTN_DOWNLOAD_STEAM = By.xpath("//div[@class='header_installsteam_btn_content']");
    private final IButton categoriesButton = getElementFactory().getButton(CATEGORIES_BUTTON_LOCATOR, "Categories Button");
    private final IButton downloadSteamButton = getElementFactory().getButton(BTN_DOWNLOAD_STEAM, "Download Steam Button");

    public MainPage() {
        super(HEADER_LOCATOR, "Main Page");
    }

    public void clickCategoriesButton() {
        categoriesButton.clickAndWait();
    }

    public void clickDownloadSteamButton() {
        downloadSteamButton.click();
    }

    public boolean isMainScreenIsDisplayed() {
        return state().waitForDisplayed();
    }
}
