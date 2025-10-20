package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.IComboBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class AgeValidationPage extends Form {

    private static final By ROOT = By.id("app_agegate");
    private static final By COMBO_DAY = By.id("ageDay");
    private static final By COMBO_MONTH = By.id("ageMonth");
    private static final By COMBO_YEAR = By.id("ageYear");
    private static final By BTN_SUBMIT = By.id("view_product_page_btn");
    private static final By BTN_CONTINUE = By.xpath("//a[contains(@class,'btn_grey_white_innerfade')]");

    private final IComboBox dayComboBox = getElementFactory().getComboBox(COMBO_DAY, "Day ComboBox");
    private final IComboBox monthComboBox = getElementFactory().getComboBox(COMBO_MONTH, "Month ComboBox");
    private final IComboBox yearComboBox = getElementFactory().getComboBox(COMBO_YEAR, "Year ComboBox");
    private final IButton submitButton = getElementFactory().getButton(BTN_SUBMIT, "Submit Button");
    private final IButton openGamePageButton = getElementFactory().getButton(BTN_CONTINUE, "Open Game Page Button");

    public AgeValidationPage() {
        super(ROOT, "Age Verification Form");
    }

    public boolean isDisplayed() {
        return state().isDisplayed();
    }

    public boolean isStandardFormVisible() {
        return submitButton.state().isDisplayed();
    }

    public boolean isOpenButtonVisible() {
        return openGamePageButton.state().isDisplayed();
    }

    public void fillAgeFormAndSubmit(String day, String month, String year) {
        dayComboBox.clickAndSelectByValue(day);
        monthComboBox.clickAndSelectByValue(month);
        yearComboBox.clickAndSelectByValue(year);
        submitButton.clickAndWait();
    }

    public void clickOpenGamePageButton() {
        openGamePageButton.clickAndWait();
    }
}
