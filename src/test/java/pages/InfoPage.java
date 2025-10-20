package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class InfoPage extends Form {
    private final IButton downloadSteamButton = getElementFactory().getButton(By.xpath("//a[@class='about_install_steam_link']"), "Download Steam Button");

    public InfoPage() {
        super(By.id("about_greeting"), "Info Page");
    }

    public void clickDownloadSteamButton() {
        downloadSteamButton.clickAndWait();
    }

    public boolean isInfoScreenIsDisplayed() {
        return state().waitForDisplayed();
    }
}
