package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementHelper;

public class CheckoutPage {

    private final WebDriver driver;
    private final ElementHelper helper;

    public CheckoutPage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By firstNameErrorMessage = By.xpath("//*[@id=\"checkout_info_container\"]/div/form/div[1]/div[4]/h3");
    private final By lastNameErrorMessage = By.xpath("//*[@id=\"checkout_info_container\"]/div/form/div[1]/div[4]/h3");
    private final By postalCodeErrorMessage = By.xpath("//*[@id=\"checkout_info_container\"]/div/form/div[1]/div[4]/h3");

    public void fillCredential(String firstName, String lastName, String postalCode){
        helper.insertText(firstNameField,firstName);
        helper.insertText(lastNameField,lastName);
        helper.insertText(postalCodeField,postalCode);
    }

    public void proceedToConfimation(){
        helper.click(continueButton);
    }

    public String getFirstNameErrorMessage(){
        return helper.waitVisible(firstNameErrorMessage).getText();
    }

    public String getLastNameErrorMessage(){
        return helper.waitVisible(lastNameErrorMessage).getText();
    }

    public String getPostalCodeErrorMessage(){
        return helper.waitVisible(postalCodeErrorMessage).getText();
    }







}
