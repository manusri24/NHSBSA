package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class JobSearchPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    // Cookie + login locators
    private By acceptAnalyticsCookies = By.xpath("//button[contains(text(),'Accept analytics cookies')]");
    private By signInLink = By.xpath("//a[contains(text(),'Sign in')]");
    private By emailField = By.xpath("/html/body/div[2]/main/div/div/form/div[1]/input");
    private By passwordField = By.xpath("/html/body/div[2]/main/div/div/form/div[2]/input");
    private By signInButton = By.xpath("/html/body/div[2]/main/div/div/form/input[2]");

    // Header Search link
    private By headerSearchLink = By.xpath("/html/body/div[1]/header[1]/nav[1]/ul[1]/li[2]/a[1]");

    // Job search form locators
    private By jobTitleField = By.xpath("/html/body/div[2]/main/div/div/div/form/fieldset[1]/div[2]/div[1]/input[1]");
    private By locationField = By.xpath("/html/body/div[2]/main/div/div/div/form/fieldset[1]/div[3]/div/div[2]/div/input");
    private By distanceDropdown = By.xpath("/html[1]/body[1]/div[2]/main[1]/div[1]/div[1]/div[1]/form[1]/fieldset[1]/div[4]/div[1]/select[1]");
    private By searchButton = By.xpath("/html/body/div[2]/main/div/div/div/form/fieldset[3]/div/div[2]/input");

    // Sign out link
    private By signOutLink = By.xpath("/html/body/div[1]/header/div/div[2]/nav/ul/li[1]/a[2]");

    public JobSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    // Step 1: Accept analytics cookies
    public void acceptCookies() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(acceptAnalyticsCookies)).click();
            System.out.println("✅ Accepted analytics cookies");
        } catch (Exception e) {
            System.out.println("⚠️ Analytics cookies not shown or already accepted");
        }
    }

    // Step 2: Login
    public void login(String email, String password) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(signInLink)).click();
            System.out.println("🟢 Clicked Sign In link");

            js.executeScript("window.scrollBy(0, 400);");
            wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));

            WebElement emailInput = driver.findElement(emailField);
            emailInput.clear();
            emailInput.sendKeys(email);

            WebElement passwordInput = driver.findElement(passwordField);
            passwordInput.clear();
            passwordInput.sendKeys(password);

            System.out.println("🟢 Entered Email and Password");

            WebElement signInBtn = driver.findElement(signInButton);
            js.executeScript("arguments[0].scrollIntoView(true);", signInBtn);
            js.executeScript("arguments[0].click();", signInBtn);
            System.out.println("✅ Clicked Sign In button");

            Thread.sleep(4000);
        } catch (Exception e) {
            System.out.println("❌ Login failed: " + e.getMessage());
        }
    }

    // Step 3: Click "Search" in header
    public void clickHeaderSearch() {
        try {
            WebElement searchLink = wait.until(ExpectedConditions.elementToBeClickable(headerSearchLink));
            js.executeScript("arguments[0].click();", searchLink);
            System.out.println("🔍 Clicked 'Search' link in header");
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("❌ Could not click search link: " + e.getMessage());
        }
    }

    // Step 4: Enter job title, location, distance, then search
    public void enterJobSearchDetails(String jobTitle, String location, String distanceText) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(jobTitleField));

            js.executeScript("window.scrollBy(0, 400);");

            WebElement jobInput = driver.findElement(jobTitleField);
            jobInput.clear();
            jobInput.sendKeys(jobTitle);
            System.out.println("💼 Job Title entered: " + jobTitle);

            WebElement locInput = driver.findElement(locationField);
            locInput.clear();
            locInput.sendKeys(location);
            System.out.println("📍 Location entered: " + location);

            WebElement distanceSelect = driver.findElement(distanceDropdown);
            Select select = new Select(distanceSelect);
            select.selectByVisibleText(distanceText);
            System.out.println("📏 Distance selected: " + distanceText);

            WebElement searchBtn = driver.findElement(searchButton);
            js.executeScript("arguments[0].scrollIntoView(true);", searchBtn);
            js.executeScript("arguments[0].click();", searchBtn);
            System.out.println("🔎 Clicked Search button");

            Thread.sleep(4000);
        } catch (Exception e) {
            System.out.println("❌ Failed to perform job search: " + e.getMessage());
        }
    }

    // Step 5: Sign out
    public void signOut() {
        try {
            js.executeScript("window.scrollTo(0, 0);");
            WebElement signOut = wait.until(ExpectedConditions.elementToBeClickable(signOutLink));
            js.executeScript("arguments[0].click();", signOut);
            System.out.println("✅ Signed out successfully");
        } catch (Exception e) {
            System.out.println("❌ Sign out failed: " + e.getMessage());
        }
    }
}
