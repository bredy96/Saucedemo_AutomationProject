package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementHelper;

public class ConfirmationPage {
    private final WebDriver driver;
    private final ElementHelper helper;

    public ConfirmationPage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By finishButton = By.id("finish");
    private final By backToHomeBtn = By.id("back-to-products");
    private final By totalAmountProducts = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[8]");
    private final By totalAmountIsZero = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[8]");
    private final By confirmationMessage = By.xpath("//*[@id=\"checkout_complete_container\"]/h2");

    public void finishOrder(){
        helper.click(finishButton);
    }

    public void goBackToHomePage(){
        helper.click(backToHomeBtn);
    }

    public String getTotalAmountProducts(){
        return helper.waitVisible(totalAmountProducts).getText();
    }

    public String getTotalAmountZero(){
        return helper.waitVisible(totalAmountIsZero).getText();
    }

    public String getConfirmationMessage(){
        return helper.waitVisible(confirmationMessage).getText();
    }

}
