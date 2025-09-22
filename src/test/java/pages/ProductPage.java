package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementHelper;

public class ProductPage {

    private final WebDriver driver;
    private final ElementHelper helper;

    public ProductPage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By addToCartButton = By.id("add-to-cart");
    private final By productDescription = By.xpath("//*[@id=\"inventory_item_container\"]/div/div/div[2]/div[2]");
    private final By productPrice = By.xpath("//*[@id=\"inventory_item_container\"]/div/div/div[2]/div[3]");
    private final By miniCartIcon = By.id("shopping_cart_container");

    public void goToMiniCart(){
        helper.click(miniCartIcon);
    }
    public String getProductPage(){
        return helper.waitVisible(productDescription).getText();
    }

    public void addProductToCart(){
        helper.click(addToCartButton);
    }

    public String getProductDescription(){
        return helper.waitVisible(productDescription).getText();
    }

    public String getProductPrice(){
        return helper.waitVisible(productPrice).getText();
    }
}
