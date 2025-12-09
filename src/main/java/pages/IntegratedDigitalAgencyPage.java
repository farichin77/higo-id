package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class IntegratedDigitalAgencyPage extends BasePage {
    public IntegratedDigitalAgencyPage(WebDriver driver) {
        super(driver);
        // Inisialisasi @FindBy
        PageFactory.initElements(driver, this);
    }

    @FindBy (xpath = "//span[normalize-space()='Kolaborasi sekarang']")
    private WebElement kolaborasiSekarangButton;


    // klik tombol Kolaborasi Sekarang
    public void clickKolaborasiSekarang() {
        kolaborasiSekarangButton.click();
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
