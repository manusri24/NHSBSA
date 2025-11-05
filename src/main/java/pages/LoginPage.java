package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    // ======= LOCATORS =======
    @FindBy(xpath = "//button[contains(text(),'Accept analytics cookies')]")
    WebElement acceptAnalyticsCookiesBtn;

    @FindBy(xpath = "//button[contains(text(),'Accept all cookies')]")
    WebElement acceptAllCookiesBtn;

    @FindBy(xpath = "//a[contains(text(),'Sign in')]")
    WebElement signInLink;

    @FindBy(id = "email")
    WebElement emailInput;

    @FindBy(id = "password")
    WebElement passwordInput;

    @FindBy(xpath = "//button[contains(text(),'Sign in')]")
    WebElement signInBtn;

    @FindBy(linkText = "Sign out")
    WebElement signOutLink;

    // ======= CONSTRUCTOR =======
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        PageFactory.initElements(driver, this);
    }

    // ======= METHODS =======

    public void acceptCookies() {
        try {
            wait.until(ExpectedConditions.visibilityOf(acceptAllCookiesBtn));
            acceptAllCookiesBtn.click();
            System.out.println("✅ Accepted all cookies");
        } catch (Exception e1) {
            try {
                wait.until(ExpectedConditions.visibilityOf(acceptAnalyticsCookiesBtn));
                acceptAnalyticsCookiesBtn.click();
                System.out.println("✅ Accepted analytics cookies");
            } catch (Exception e2) {
                System.out.println("⚠️ No cookies popup found");
            }
        }
    }

    public void clickSignIn() {
        wait.until(ExpectedConditions.elementToBeClickable(signInLink)).click();
        System.out.println("🟢 Clicked Sign In button");
    }

    public void performLogin(String email, String password) {
        try {
            // Wait for login page
            wait.until(ExpectedConditions.urlContains("login"));
            Thread.sleep(2000);

            // Scroll down to reveal email/password fields
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 400);");
            Thread.sleep(1500);

            wait.until(ExpectedConditions.visibilityOf(emailInput)).clear();
            emailInput.sendKeys(email);
            wait.until(ExpectedConditions.visibilityOf(passwordInput)).clear();
            passwordInput.sendKeys(password);

            System.out.println("✉️ Entered email and password");

            wait.until(ExpectedConditions.elementToBeClickable(signInBtn)).click();
            System.out.println("🔐 Submitted login form");

            // Wait for redirect to dashboard or homepage
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("login")));
            System.out.println("✅ Login successful");
        } catch (Exception e) {
            System.out.println("⚠️ Login failed: " + e.getMessage());
        }
    }

    public void signOut() {
        try {
            // Scroll up (in case Sign Out link is hidden)
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
            wait.until(ExpectedConditions.elementToBeClickable(signOutLink)).click();
            System.out.println("🚪 Signed out successfully");
        } catch (Exception e) {
            System.out.println("⚠️ Sign out failed: " + e.getMessage());
        }
    }
}
