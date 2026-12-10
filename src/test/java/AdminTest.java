import org.testng.annotations.Test;
import pages.CyclesPage;
import pages.LoginPage;
import pages.ServicesPage;

public class AdminTest extends BaseTest {

    @Test
    public void openAdminSite() {
        driver.get("https://admin.mazenyasser.me");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("admin@admin.com", "password");
        CyclesPage cyclesPage = new CyclesPage(driver);
        cyclesPage.addCycle("Test Cycle", "90", "Created by automation");
    }
  @Test (dependsOnMethods = "openAdminSite")
   public void addServiceTest() throws InterruptedException {

       ServicesPage servicesPage = new ServicesPage(driver);
       servicesPage.addService("Test Service", "Created by automation");

   }
    @Test(dependsOnMethods = "openAdminSite")
    public void logoutTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.logout();
    }
}