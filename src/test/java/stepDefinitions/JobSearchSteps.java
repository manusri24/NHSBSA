package stepDefinitions;

import io.cucumber.java.en.Given;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class JobSearchSteps {

    WebDriver driver;
    WebDriverWait wait;

    @Given("I perform full login, job search, and sign out flow in Chrome and Firefox")
    public void i_perform_full_login_job_search_and_sign_out_flow_in_chrome_and_firefox() throws InterruptedException {
        runTestInBrowser("chrome");
        runTestInBrowser("firefox");
    }

    private void runTestInBrowser(String browser) throws InterruptedException {
        System.out.println("🚀 Starting NHS Jobs test in " + browser.toUpperCase());

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Open the NHS Jobs website
        driver.get("https://www.jobs.nhs.uk/");
        Thread.sleep(2000);

        // Accept analytics cookies
        try {
            WebElement acceptCookies = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Accept analytics cookies')]")));
            acceptCookies.click();
            System.out.println("🍪 Accepted analytics cookies");
        } catch (Exception e) {
            System.out.println("⚠️ No analytics cookie banner found");
        }

        // Click Sign In
        try {
            WebElement signInBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'Sign in')]")));
            signInBtn.click();
            System.out.println("🔑 Clicked Sign In");
        } catch (Exception e) {
            System.out.println("⚠️ Could not click Sign In: " + e.getMessage());
        }

        Thread.sleep(4000);

        // Scroll to login form
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500);");
        Thread.sleep(1500);

        // Enter credentials
        try {
            WebElement emailInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("/html[1]/body[1]/div[2]/main[1]/div[1]/div[1]/form[1]/div[1]/input[1]")));
            WebElement passwordInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("/html[1]/body[1]/div[2]/main[1]/div[1]/div[1]/form[1]/div[2]/input[1]")));

            emailInput.sendKeys("ranbir.kapoor2276@gmail.com");
            passwordInput.sendKeys("ranbir.kapoor2276@gmail.com");
            Thread.sleep(1000);

            WebElement signInSubmit = driver.findElement(
                    By.xpath("/html[1]/body[1]/div[2]/main[1]/div[1]/div[1]/form[1]/input[2]"));
            signInSubmit.click();
            System.out.println("🟢 Submitted login");
        } catch (Exception e) {
            System.out.println("⚠️ Login failed: " + e.getMessage());
        }

        Thread.sleep(6000);

        // Navigate to Search page
        try {
            WebElement searchLink = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html[1]/body[1]/div[1]/header[1]/nav[1]/ul[1]/li[2]/a[1]")));
            searchLink.click();
            System.out.println("🧭 Opened Search Page");
        } catch (Exception e) {
            System.out.println("⚠️ Search link not found: " + e.getMessage());
        }

        Thread.sleep(3000);
        js.executeScript("window.scrollBy(0, 600);");
        Thread.sleep(1500);

        // Fill in job search form
        try {
            WebElement jobTitleInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("/html[1]/body[1]/div[2]/main[1]/div[1]/div[1]/div[1]/form[1]/fieldset[1]/div[2]/div[1]/input[1]")));
            WebElement locationInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("/html[1]/body[1]/div[2]/main[1]/div[1]/div[1]/div[1]/form[1]/fieldset[1]/div[3]/div[1]/div[2]/div[1]/input[1]")));
            WebElement distanceDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("/html[1]/body[1]/div[2]/main[1]/div[1]/div[1]/div[1]/form[1]/fieldset[1]/div[4]/div[1]/select[1]")));

            jobTitleInput.clear();
            jobTitleInput.sendKeys("Nurse Associate");
            locationInput.clear();
            locationInput.sendKeys("London");
            distanceDropdown.sendKeys("10 miles");
            System.out.println("✍️ Entered job title, location, and distance");

            Thread.sleep(2000);

            WebElement searchBtn = driver.findElement(
                    By.xpath("/html[1]/body[1]/div[2]/main[1]/div[1]/div[1]/div[1]/form[1]/fieldset[3]/div[1]/div[2]/input[1]"));
            searchBtn.click();
            System.out.println("🔍 Clicked Search");
        } catch (Exception e) {
            System.out.println("❌ Job search failed: " + e.getMessage());
        }

        Thread.sleep(5000);

        // Scroll up and sign out
        try {
            js.executeScript("window.scrollTo(0, 0);");
            Thread.sleep(2000);
            WebElement signOut = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html[1]/body[1]/div[1]/header[1]/div[1]/div[2]/nav[1]/ul[1]/li[1]/a[2]")));
            signOut.click();
            System.out.println("👋 Signed out successfully");
        } catch (Exception e) {
            System.out.println("⚠️ Sign out failed: " + e.getMessage());
        }

        Thread.sleep(3000);
        driver.quit();
        System.out.println("🧹 Closed browser: " + browser.toUpperCase());
        System.out.println("--------------------------------------------------");
    }
}
