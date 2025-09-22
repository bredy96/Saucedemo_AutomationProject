package tests;
import base.BaseTest;
import org.junit.jupiter.api.*;
import pages.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class SauceDemoTests extends BaseTest {

    @Test @DisplayName("Login cu date valide")
    @Order(1) @Tag("pozitiv")
    public void loginFlow() {
        loginPage.fillLogin("standard_user","secret_sauce");
        loginPage.proocedToHomePage();
        assertTrue(homePage.verifyOrderHeader());
    }

    @Test @DisplayName("Log out flow")
    @Order(2) @Tag("pozitiv")
    public void logoutFlow(){
        loginPage.fillDateValide();
        loginPage.proocedToHomePage();
        homePage.clickHamburgerMenu();
        homePage.clickLogoutIcon();
        boolean isLoginButtonDisplayed = loginPage.verifyLoginButton();
        assertTrue(isLoginButtonDisplayed);
    }

    @Test @DisplayName("check out flow cu 1 produs")
    @Order(3) @Tag("pozitiv")
    public void completePurchaseFlowOneProduct(){
        loginPage.fillDateValide();
        loginPage.proocedToHomePage();
        homePage.proceedToProductPage();
        String price = productPage.getProductPrice();
        assertEquals("$15.99",price);
        assertTrue(productPage.getProductDescription().contains("Get your testing superhero on with the Sauce Labs bolt T-shirt."));
        productPage.addProductToCart();
        productPage.goToMiniCart();
        boolean isCardHeaderDisplayed = miniCartPage.verifyCartHeader();
        assertTrue(isCardHeaderDisplayed);
        miniCartPage.proceedToCheckOut();
        checkoutPage.fillCredential("alex", "radu", "410410");
        checkoutPage.proceedToConfimation();
        confirmationPage.finishOrder();
        confirmationPage.goBackToHomePage();
    }

    @Test @DisplayName("checkout flow cu toate produse")
    @Order(4) @Tag("pozitiv")
    public void completePurchaseFlowAllProducts(){
        loginPage.fillDateValide();
        loginPage.proocedToHomePage();
        homePage.addAllProductsToCart();
        homePage.proceedToMiniCart();
        miniCartPage.proceedToCheckOut();
        checkoutPage.fillCredential("Radu","Andrei","410212");
        checkoutPage.proceedToConfimation();
        String msgPrice = confirmationPage.getTotalAmountProducts();
        assertEquals("Total: $140.34",msgPrice);
        confirmationPage.finishOrder();
        confirmationPage.goBackToHomePage();
    }

    @Test @DisplayName("Error message login")
    @Order(5) @Tag("negativ")
    public void loginWrongPasswordMessage(){
        loginPage.fillLogin("standard_user","secret_sos");
        loginPage.proocedToHomePage();
        String msg = loginPage.getErrorMessage();
        assertEquals("Epic sadface: Username and password do not match any user in this service",msg);
    }

    @Test @DisplayName("checkout flow fara produs")
    @Order(6) @Tag("negativ")
    public void checkCompletePurchaseFlowWithoutProdcuts(){
        loginPage.fillDateValide();
        loginPage.proocedToHomePage();
        homePage.proceedToMiniCart();
        miniCartPage.proceedToCheckOut();
        checkoutPage.fillCredential("Radu","Mark","410212");
        checkoutPage.proceedToConfimation();
        String priceIsZero = confirmationPage.getTotalAmountZero();
        assertEquals("Total: $0.00",priceIsZero);
        confirmationPage.finishOrder();
        String confirmationMessage = confirmationPage.getConfirmationMessage();
        assertEquals("Thank you for your order!",confirmationMessage);
        confirmationPage.goBackToHomePage();
    }

    @Test @DisplayName("testare messaj lipsa username")
    @Order(7) @Tag("negativ")
    public void checkMissingUsernameMsgCheckoutPage(){
        loginPage.fillDateValide();
        loginPage.proocedToHomePage();
        homePage.addTShirt();
        homePage.proceedToMiniCart();
        miniCartPage.proceedToCheckOut();
        checkoutPage.fillCredential("","alex","121");
        checkoutPage.proceedToConfimation();
        String msg = checkoutPage.getFirstNameErrorMessage();
        assertEquals("Error: First Name is required",msg);
    }

    @Test @DisplayName("testare mesaj lipsa last name")
    @Order(8) @Tag("negativ")
    public void checkMissingPasswordMsgCheckoutPage(){
        loginPage.fillDateValide();
        loginPage.proocedToHomePage();
        homePage.addBackback();
        homePage.proceedToMiniCart();
        miniCartPage.proceedToCheckOut();
        checkoutPage.fillCredential("Radu","","4121213");
        checkoutPage.proceedToConfimation();
        String msg = checkoutPage.getLastNameErrorMessage();
        assertEquals("Error: Last Name is required",msg);
    }

    @Test @DisplayName("testare mesaj lipsa postcode")
    @Order(9) @Tag("negativ")
    public void checkMissingPostcodeMsgCheckoutPage(){
        loginPage.fillDateValide();
        loginPage.proocedToHomePage();
        homePage.addBackback();
        homePage.proceedToMiniCart();
        miniCartPage.proceedToCheckOut();
        checkoutPage.fillCredential("Eva","Eve","");
        checkoutPage.proceedToConfimation();
        String msg = checkoutPage.getPostalCodeErrorMessage();
        assertEquals("Error: Postal Code is required", msg);
    }
}
