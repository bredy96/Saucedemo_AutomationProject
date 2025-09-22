package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.*;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    public HomePage homePage;
    public LoginPage loginPage;
    public ProductPage productPage;
    public MiniCartPage miniCartPage;
    public CheckoutPage checkoutPage;
    public ConfirmationPage confirmationPage;



    @BeforeAll

    public static void setUpBrowser(){
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach

    public void openBrowser(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        driver.get("https://www.saucedemo.com/");

        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        miniCartPage = new MiniCartPage(driver);
        productPage = new ProductPage(driver);
        checkoutPage = new CheckoutPage(driver);
        confirmationPage = new ConfirmationPage(driver);
    }

    @AfterEach
    public void closeBrowser(){
        if(driver != null){
            driver.quit();
        }
    }

}
