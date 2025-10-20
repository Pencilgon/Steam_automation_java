package utils;

import org.awaitility.Awaitility;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.Set;

import static aquality.selenium.browser.AqualityServices.getBrowser;

public final class BrowserHelper {

    private BrowserHelper() {
    }

    public static void scrollToElement(
            WebDriver driver,
            By locator,
            Duration timeout,
            Duration pollInterval
    ) {
        Actions actions = new Actions(driver);

        Awaitility.await()
                .pollInterval(pollInterval)
                .atMost(timeout)
                .ignoreException(NoSuchElementException.class)
                .untilAsserted(() -> {
                    actions.sendKeys(Keys.PAGE_DOWN).perform();
                    WebElement el = driver.findElement(locator);
                    if (!el.isDisplayed()) {
                        throw new AssertionError(
                                String.format("Element is found but not in displayed state: %s", locator)
                        );
                    }
                });
    }

    public static void switchToNewWindow(Set<String> handlesBefore) {
        Set<String> handlesAfter = getBrowser().getDriver().getWindowHandles();
        handlesAfter.removeAll(handlesBefore);
        if (handlesAfter.isEmpty()) {
            throw new IllegalStateException("New Window was not opened");
        }
        String newWindow = handlesAfter.iterator().next();
        getBrowser().getDriver().switchTo().window(newWindow);
    }
}
