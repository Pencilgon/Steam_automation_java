package utils;

import aquality.selenium.browser.AqualityServices;
import com.google.gson.Gson;
import lombok.experimental.UtilityClass;
import models.AgeVerificationData;
import models.DownloadFileData;
import models.EnvironmentData;
import models.NavigationData;

import java.io.FileNotFoundException;
import java.io.FileReader;

@UtilityClass
public class SettingsTestData {
    public final String RESOURCES_PATH = "src/test/resources/";
    public final String TEST_DATA_PATH = RESOURCES_PATH + "testData/";
    private final Gson GSON = new Gson();

    private <T> T deserializeJson(String filePath, Class<T> tClass) {
        try {
            return GSON.fromJson(new FileReader(filePath), tClass);
        } catch (FileNotFoundException e) {
            AqualityServices.getLogger().error("Settings file %s not found or incorrect. Error msg: %s".formatted(filePath, e));
            throw new RuntimeException(e);
        }
    }

    public EnvironmentData getEnvData() {
        String envConfigPath = RESOURCES_PATH + "environment.json";
        return deserializeJson(envConfigPath, EnvironmentData.class);
    }

    public AgeVerificationData getBirthDateData() {
        String ageVerificationConfigPath = TEST_DATA_PATH + "ageVerificationData.json";
        return deserializeJson(ageVerificationConfigPath, AgeVerificationData.class);
    }

    public DownloadFileData getDownloadFileData() {
        String steamDownloadFileConfigPath = TEST_DATA_PATH + "steamDownloadFileData.json";
        return deserializeJson(steamDownloadFileConfigPath, DownloadFileData.class);
    }

    public NavigationData getNavigationData() {
        String steamNavigationConfigPath = TEST_DATA_PATH + "steamNavigationData.json";
        return deserializeJson(steamNavigationConfigPath, NavigationData.class);
    }
}
