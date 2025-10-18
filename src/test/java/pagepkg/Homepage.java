package pagepkg;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class Homepage {
	WebDriver driver;

    By loginIcon = By.xpath("//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a");
    String expectedTitle = "Best Body Perfume Brand for Men and Women Online in India – House of EM5";

    public Homepage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean verifyHomePageTitle() {
        return driver.getTitle().equals(expectedTitle);
    }

    public void clickLogin() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(loginIcon)).click();
    }
}
