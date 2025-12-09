package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



import java.time.Duration;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
        // Inisialisasi @FindBy
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[contains(@class,'peer-checked')]//span[contains(text(),'Layanan HIGO')]")
    private WebElement layananHigoLabel;

    @FindBy(xpath = "//p[contains(text(),'Optimalkan performa iklan dengan strategi yang tep')]")
    private WebElement wifiAdvertisingLabel;


    @FindBy(xpath = "//label[contains(@class,'peer-checked')]//span[contains(text(),'HIGOspot')]")
    private WebElement higospotLabel;

    @FindBy(xpath = "//label[contains(@class,'peer-checked')]//span[contains(text(),'Integrated Digital Agency')]")
    private WebElement integratedDigitalAgencyLabel;

    @FindBy(xpath = "//label[contains(@class,'peer-checked')]//span[contains(text(),'Specio AI')]")
    private WebElement specioAiLabel;

    @FindBy(xpath = "//div[contains(@class,'min-w-0') and contains(@class,'basis-11/12')]//a")
    private WebElement hubungiLebihLanjutButton;

    @FindBy(xpath = "//h6[text()='HIGOspot']")
    private WebElement higoSpotHubungiSection;

    @FindBy (xpath = "//h6[normalize-space()='Integrated Digital Agency']")
    private WebElement integratedDigitalAgencySection;

    @FindBy (xpath = "//span[normalize-space()='Blog']")
    private WebElement blogLabel;

    // Klik Layanan HIGO
    public void clickLayananHigoLabel() {
        layananHigoLabel.click();
    }
    public void clickWifiAdvertisingLabel() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions actions = new Actions(driver);
    }
    // Klik HIGOspot
    public void clickHigospotLabel() {
        higospotLabel.click();
    }

    //Higo spot hub lebih lanjut
    public void clickHigoSpotHubungiSection() {
        higoSpotHubungiSection.click();
    }
    // hubungi lebih lanjut
    public void clickHubungiLebihLanjutButton() {
        hubungiLebihLanjutButton.click();
    }
    // klik Integrated Digital Agency
    public void clickhubungiIntegratedDigitalAgencySection() {
        integratedDigitalAgencySection.click();
    }
    //klik blog
    public void clickBlogLabel() {
        blogLabel.click();
    }

    public void scrollToWifiAdvertisingText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(hubungiLebihLanjutButton));

        // Scroll ke elemen
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hubungiLebihLanjutButton);
    }

    public void scrollDownSmoothly(int totalPixels, int step) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        int scrolled = 0;
        while (scrolled < totalPixels) {
            // Bisa tambah step sedikit lebih besar untuk lebih cepat
            js.executeScript("window.scrollBy(0, arguments[0]);", step);
            scrolled += step;

            try {
                Thread.sleep(100); // delay 100ms antar scroll untuk smooth
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


}




