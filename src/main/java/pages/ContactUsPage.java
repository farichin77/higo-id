package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ContactUsPage extends BasePage {
    public ContactUsPage(WebDriver driver) {
        super(driver);
        // Inisialisasi @FindBy
        PageFactory.initElements(driver, this);
    }
    @FindBy(name = "fullName")
    private WebElement fullNameField;

    @FindBy(name = "email")
    private WebElement emailField;

    @FindBy(name = "phoneNumber")
    private WebElement phoneNumberField;

    @FindBy(xpath = "//input[@name='companyName']")
    private WebElement companyNameField;

    @FindBy (name = "service")
    private WebElement serviceDropdown;

    @FindBy (xpath = "//option[@value='Wifi Advertising' and text()='WiFi Advertising']")
    private WebElement wifiAdvertisingOption;

    @FindBy (xpath = "//option[text()='HIGOspot']")
    private WebElement higoSpotOption;

    @FindBy (name = "message")
    private WebElement messageField;

    @FindBy (xpath = "//button[@type='submit']")
    private WebElement submitButton;

    @FindBy (xpath = "//option[@value='Integrated Digital Agency']")
    private WebElement integratedDigitalAgencyOption;

    // isi nama
    public void enterFullName(String name) {
        fullNameField.sendKeys(name);
    }

    // isi email
    public void enterEmail(String email) {
        emailField.sendKeys(email);
    }

    // isi phone number
    public void enterPhoneNumber(String phone) {
        phoneNumberField.sendKeys(phone);
    }

    // isi company name
    public void enterCompanyName(String company) {
        companyNameField.sendKeys(company);
    }

    // klik service dropdown
    public void clickServiceDropdown() {
        serviceDropdown.click();
    }

    // pilih wifi advertising
    public void clickWifiAdvertisingOption() {
        wifiAdvertisingOption.click();
    }

    // pilih higo spot
    public void clickHigoSpotOption() {
        higoSpotOption.click();
    }

    // pilih integrated digital agency
    public void clickIntegratedDigitalAgencyOption() {
        integratedDigitalAgencyOption.click();
    }

    // isi message
    public void enterMessage(String message) {
        messageField.sendKeys(message);
    }
    //klik submit
    public void clickSubmitButton() {
        submitButton.click();
    }
    // verifikasi tombol Submit tanpa klik
    public boolean isSubmitButtonVisible() {
        return submitButton.isDisplayed();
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
