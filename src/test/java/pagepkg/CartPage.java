package pagepkg;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
public class CartPage {
	WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void captureScreenshot(String filename) throws IOException {
        
        File screenshotDir = new File(System.getProperty("user.dir") + "/Screenshots");

        
        if (!screenshotDir.exists()) {
            screenshotDir.mkdir();
        }

        
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        
        File dest = new File(screenshotDir, filename + ".png");

       
        FileUtils.copyFile(src, dest);

        System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
    }
}
