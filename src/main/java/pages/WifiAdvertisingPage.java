package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WifiAdvertisingPage {

    private WebDriver driver;

    public WifiAdvertisingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h6[normalize-space()='Pembuatan profil']")
    private WebElement pembuatanProfilHeading;

    @FindBy(xpath = "//span[contains(@class,'text-blue-700') and contains(@class,'font-medium')]")
    private WebElement beriklanSekarangButton;

    //klik pembuatan profil
    public void clickPembuatanProfilHeading() {
        pembuatanProfilHeading.click();
    }

    //berikan sekarang button
    public WebElement getBeriklanSekarangButton() {
        return beriklanSekarangButton;
    }

    //klik beriklan sekarang
    public void clickBeriklanSekarangButton() {
        beriklanSekarangButton.click();
    }
    public boolean isBeriklanSekarangButtonVisible() {
        return beriklanSekarangButton.isDisplayed();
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

