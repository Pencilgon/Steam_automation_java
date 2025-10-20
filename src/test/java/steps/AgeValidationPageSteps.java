package steps;

import org.testng.Assert;
import pages.AgeValidationPage;
import utils.SettingsTestData;

public class AgeValidationPageSteps {
    private static final AgeValidationPage AGE_VALIDATION_PAGE = new AgeValidationPage();

    public static void handleAgeValidationIfPresent() {
        if (!AGE_VALIDATION_PAGE.isDisplayed()) {
            return;
        }
        if (AGE_VALIDATION_PAGE.isStandardFormVisible()) {
            fillAgeFormAndSubmit();
        } else if (AGE_VALIDATION_PAGE.isOpenButtonVisible()) {
            AGE_VALIDATION_PAGE.clickOpenGamePageButton();
        } else {
            Assert.fail("Age validation page is displayed, but neither the form nor the open button are visible.");
        }
    }

    private static void fillAgeFormAndSubmit() {
        var birthDate = SettingsTestData.getBirthDateData();
        AGE_VALIDATION_PAGE.fillAgeFormAndSubmit(birthDate.getDay(), birthDate.getMonth(), birthDate.getYear());
    }
}
