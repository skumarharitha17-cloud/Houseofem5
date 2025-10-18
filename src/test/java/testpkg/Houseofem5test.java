package testpkg;

import basepkg.Baseclass;
import pagepkg.Homepage;

import org.testng.Assert;
import org.testng.annotations.*;
import pagepkg.*;
public class Houseofem5test extends Baseclass {
	Homepage home;
    LoginPage login;
    CollectionPage collection;
    CartPage cart;

    @BeforeClass
    public void launchApp() {
        setup();
        home = new Homepage(driver);
        login = new LoginPage(driver);
        collection = new CollectionPage(driver);
        cart = new CartPage(driver);
       
    }

    @Test
    public void testHouseOfEM5() throws Exception {
        Assert.assertTrue(home.verifyHomePageTitle(), "Homepage title mismatch!");

        home.clickLogin();
        login.login("Demouserbot07@gmail.com", "123123");
        Assert.assertTrue(login.verifyLoginSuccess(), "Login failed!");

        collection.openFirstCollection();
        collection.sortProducts();
        collection.addFirstProductToCart();
//        collection.newArrivals.openNewArrivalsMenu();

        cart.captureScreenshot("Cart_Screenshot");
    }

    @AfterClass
    public void closeBrowser() {
        tearDown();
    }
}
