package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementHelper;

public class MiniCartPage {

    private final WebDriver driver;
    private final ElementHelper helper;

    public MiniCartPage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By checkoutButton = By.id("checkout");
    private final By yourCartHeader = By.xpath("//*[@id=\"header_container\"]/div[2]/span");

    public void proceedToCheckOut(){
        helper.click(checkoutButton);
    }

    public boolean verifyCartHeader(){
        if(helper.isPresent(yourCartHeader))
            return true;
        else
            return false;
    }

}
