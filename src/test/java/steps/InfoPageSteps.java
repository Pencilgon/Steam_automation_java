package steps;

import org.testng.Assert;
import pages.InfoPage;
import utils.FileUtils;
import utils.SettingsTestData;

import java.io.File;

public class InfoPageSteps {
    private static final InfoPage INFO_PAGE = new InfoPage();

    public static void downloadSteamAndVerify(String expectedFileName, String downloadPath) {
        INFO_PAGE.clickDownloadSteamButton();
        File file = new File(downloadPath, expectedFileName);
        boolean isDownloaded = FileUtils.isFileExists(file);

        Assert.assertTrue(isDownloaded,
                String.format("File '%s' was not downloaded in %s seconds to path: %s",
                        expectedFileName,
                        SettingsTestData.getEnvData().getWait(),
                        downloadPath));
    }

    public static void assertInfoScreenIsDisplayed() {
        Assert.assertTrue(INFO_PAGE.isInfoScreenIsDisplayed(), "Info page is not displayed");
    }
}
