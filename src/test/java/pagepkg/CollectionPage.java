package pagepkg;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CollectionPage {
	WebDriver driver;

    By collectionsMenu = By.xpath("//a[contains(text(),'Collections')]");
    By firstCollection = By.xpath("(//a[contains(@href,'collections')])[2]");
    By sortDropdown = By.id("SortBy");
    By newArrivalMenu = By.xpath("//a[text()='New Arrivals']");
    By firstProduct = By.xpath("(//a[contains(@class,'product-card')])[1]");
    By addToCart = By.xpath("//button[contains(text(),'Add to cart')]");

    public CollectionPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openFirstCollection() {
        Actions act = new Actions(driver);
        WebElement menu = driver.findElement(collectionsMenu);
        act.moveToElement(menu).perform();
        driver.findElement(firstCollection).click();
    }

    public void sortProducts() {
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByIndex(2); 
    }
    public void openNewArrivalsMenu() {
        Actions act = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(newArrivalMenu));
        act.moveToElement(menu).perform();
    }
    public void addFirstProductToCart() {
        Actions act = new Actions(driver);
        WebElement product = driver.findElement(firstProduct);
        act.moveToElement(product).perform();
        driver.findElement(addToCart).click();
    }
}
