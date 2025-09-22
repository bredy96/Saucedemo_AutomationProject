package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementHelper;

public class LoginPage {

    private final WebDriver driver;
    private final ElementHelper helper;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton =  By.id("login-button");
    private final By errorMessage = By.cssSelector("#login_button_container h3");

   public void fillLogin(String username, String password){

        helper.insertText(usernameField,username);
        helper.insertText(passwordField,password);
   }

    public void proocedToHomePage(){
        helper.click(loginButton);
    }

    public String getErrorMessage(){
        return helper.waitVisible(errorMessage).getText();
    }

    public boolean verifyLoginButton(){
        if(helper.isPresent(loginButton))
            return true;
        else
            return false;
    }

    public void fillDateValide(){
        String usernameValid = "standard_user";
        String passwordValid = "secret_sauce";

        helper.insertText(usernameField,usernameValid);
        helper.insertText(passwordField,passwordValid);
    }

}
