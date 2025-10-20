package tests;

import aquality.selenium.browser.AqualityServices;
import org.testng.annotations.Test;
import steps.InfoPageSteps;
import steps.MainPageSteps;
import utils.SettingsTestData;

public class SteamDownloadTest extends BaseTest {
    private final static String EXPECTED_FILE_NAME = SettingsTestData.getDownloadFileData().getExpectedFileName();
    private static final String DOWNLOAD_PATH = AqualityServices.getBrowser().getDownloadDirectory();

    @Test
    public void testDownloadSteam() {
        MainPageSteps.assertMainScreenIsDisplayed();
        MainPageSteps.clickDownloadSteamButton();
        InfoPageSteps.assertInfoScreenIsDisplayed();
        InfoPageSteps.downloadSteamAndVerify(EXPECTED_FILE_NAME, DOWNLOAD_PATH);
    }
}
