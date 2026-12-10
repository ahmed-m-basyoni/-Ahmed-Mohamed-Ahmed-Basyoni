import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SubscriptionPage;

public class SubscriptionTest extends BaseTest {

    @Test
    public void checkActiveSubscription() {
        driver.get("https://member.mazenyasser.me");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("member2@example.com", "password");
        SubscriptionPage subscriptionPage = new SubscriptionPage(driver);
        subscriptionPage.openSubscription();
        Assert.assertTrue(subscriptionPage.isPlanActive());
        subscriptionPage.signOut();
    }
}