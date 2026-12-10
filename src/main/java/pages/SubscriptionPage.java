package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SubscriptionPage {

    WebDriver driver;
    WebDriverWait wait;

    public SubscriptionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openSubscription() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space()='Subscription']"))).click();
    }

    public void signOut() {
        clickWithRetry("Profile");

        WebElement signOutBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[normalize-space()='Sign Out']")));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", signOutBtn);

        clickWithRetry("Sign Out");
    }

    public boolean isPlanActive() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[normalize-space()='Package21']")));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[normalize-space()='active']")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    private void clickWithRetry(String text) {
        for (int i = 1; i <= 5; i++) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[normalize-space()='" + text + "']"))).click();
                return;
            } catch (TimeoutException | StaleElementReferenceException
                     | ElementClickInterceptedException e) {
                System.out.println("المحاولة " + i + " على " + text + " فشلت");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        throw new RuntimeException("مش قادر يدوس على " + text);
    }
}