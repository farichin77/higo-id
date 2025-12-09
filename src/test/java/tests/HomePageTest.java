package tests;

import core.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class HomePageTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(HomePageTest.class);

    @Test(priority = 1)
    public void wifiAdvertisingTest() {
        System.out.println("Start test: wifiAdvertisingTest");

        HomePage homePage = new HomePage(driver);
        homePage.scrollDownSmoothly(1500, 100);
        homePage.clickHubungiLebihLanjutButton();

        WifiAdvertisingPage wifiAdvertisingPage = new WifiAdvertisingPage(driver);
        wifiAdvertisingPage. scrollDownSmoothly(4400, 100);
        wifiAdvertisingPage.clickBeriklanSekarangButton();

        ContactUsPage contactUsPage = new ContactUsPage(driver);
        contactUsPage.enterFullName("andrew");
        contactUsPage.enterEmail("andrew@gmail.com");
        contactUsPage.enterPhoneNumber("+628123456789");
        contactUsPage.scrollDownSmoothly(400, 30);
        contactUsPage.enterCompanyName("andrew corp");
        contactUsPage.clickServiceDropdown();
        contactUsPage.clickWifiAdvertisingOption();
        contactUsPage.enterMessage("Ingin beriklan di wifi anda");
        contactUsPage.isSubmitButtonVisible();
        Assert.assertTrue(contactUsPage.isSubmitButtonVisible(), "Tombol Submit tidak terlihat!");

        System.out.println("Completed test: wifiAdvertisingTest");

    }

    @Test (priority = 2)
    public void higoSpotTest() {
        System.out.println("Start test: higoSpotTest");
        HomePage homePage = new HomePage(driver);
        homePage.scrollDownSmoothly(1500, 100);
        homePage.clickHigoSpotHubungiSection();

        HigoSpotPage higoSpotPage = new HigoSpotPage(driver);
        higoSpotPage.scrollDownSmoothly(4500, 100);
        higoSpotPage.clickGabungSekarang();
        ContactUsPage contactUsPage = new ContactUsPage(driver);
        contactUsPage.enterFullName("brian");
        contactUsPage.enterEmail("brian@gmail.com");
        contactUsPage.enterPhoneNumber("+628987654321");
        contactUsPage.scrollDownSmoothly(400, 30);
        contactUsPage.enterCompanyName("brian corp");
        contactUsPage.clickServiceDropdown();
        contactUsPage.clickHigoSpotOption();
        contactUsPage.enterMessage("Ingin bergabung dengan HIGOspot");
        contactUsPage.isSubmitButtonVisible();
        Assert.assertTrue(contactUsPage.isSubmitButtonVisible(), "Tombol Submit tidak terlihat!");

        System.out.println("Completed test: higoSpotTest");

    }
    @Test (priority = 3)
    public void integratedDigitalAgencytest (){
        System.out.println("Start test: integratedDigitalAgencytest");
        HomePage homePage = new HomePage (driver);
        homePage.scrollDownSmoothly(1700,100);
        homePage.clickhubungiIntegratedDigitalAgencySection();

        IntegratedDigitalAgencyPage integratedDigitalAgencyPage = new IntegratedDigitalAgencyPage(driver);
        integratedDigitalAgencyPage.scrollDownSmoothly(4000,100);
        integratedDigitalAgencyPage.clickKolaborasiSekarang();

        ContactUsPage contactUsPage = new ContactUsPage(driver);
        contactUsPage.enterFullName("charles");
        contactUsPage.enterEmail("charles@gmail.com");
        contactUsPage.enterPhoneNumber("+628765432109");
        contactUsPage.scrollDownSmoothly(400,30);
        contactUsPage.enterCompanyName("charles corp");
        contactUsPage.clickServiceDropdown();
        contactUsPage.clickIntegratedDigitalAgencyOption();
        contactUsPage.enterMessage("Ingin berkolaborasi dengan Integrated Digital Agency");
        contactUsPage.isSubmitButtonVisible();
        Assert.assertTrue(contactUsPage.isSubmitButtonVisible(), "Tombol Submit tidak terlihat!");

        System.out.println("Completed test: integratedDigitalAgencytest");
    }
}
