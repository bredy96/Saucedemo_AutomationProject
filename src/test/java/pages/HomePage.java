package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementHelper;

public class HomePage {

    private final WebDriver driver;
    private final ElementHelper helper;

    public HomePage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By cartIcon = By.id("shopping_cart_container");
    private final By logOutIcon = By.id("logout_sidebar_link");
    private final By hamburgerMenu = By.id("react-burger-menu-btn");
    private final By addCartBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By addCartTShirt = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    private final By addCartOnesie = By.id("add-to-cart-sauce-labs-onesie");
    private final By addCartBikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    private final By addCartJacket = By.id("add-to-cart-sauce-labs-fleece-jacket");
    private final By addCartBluse = By.id("add-to-cart-test.allthethings()-t-shirt-(red)");
    private final By productHeader = By.xpath("//*[@id=\"header_container\"]/div[2]/span");
    private final By tShirtProduct = By.id("item_1_img_link");

    public void proceedToMiniCart(){
        helper.click(cartIcon);
    }

    public void clickLogoutIcon(){
        helper.click(logOutIcon);
    }

    public void clickHamburgerMenu(){
        helper.click(hamburgerMenu);
    }

    public void addBikeLight(){
        helper.click(addCartBikeLight);
    }

    public void addBackback(){
        helper.click(addCartBackpack);
    }

    public void addTShirt(){
        helper.click(addCartTShirt);
    }

    public void addOnesie(){
        helper.click(addCartOnesie);
    }

    public void addJacket(){
        helper.click(addCartJacket);
    }
    public void addBluse(){
        helper.click(addCartBluse);
    }

    public boolean verifyOrderHeader(){
        if(helper.isPresent(productHeader))
            return true;
        else
            return false;
    }

    public void proceedToProductPage(){
        helper.click(tShirtProduct);
    }

    public void addAllProductsToCart(){
        helper.click(addCartBikeLight);
        helper.click(addCartBackpack);
        helper.click(addCartOnesie);
        helper.click(addCartJacket);
        helper.click(addCartBluse);
        helper.click(addCartTShirt);
    }

}
