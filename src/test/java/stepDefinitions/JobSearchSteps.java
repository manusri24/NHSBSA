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

    @Given("I perform full login, job search, save job, and sign out flow in Chrome and Firefox")
    public void i_perform_full_login_job_search_save_job_and_sign_out_flow_in_chrome_and_firefox() throws InterruptedException {
        runTestInBrowser("chrome");
        runTestInBrowser("firefox");
    }

    private void runTestInBrowser(String browser) throws InterruptedException {
        System.out.println("🚀 Starting NHS Jobs test in " + browser.toUpperCase());

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://www.jobs.nhs.uk/");
        Thread.sleep(2000);

        // Accept cookies
        try {
            WebElement acceptCookies = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Accept analytics cookies')]")));
            acceptCookies.click();
            System.out.println("🍪 Accepted analytics cookies");
        } catch (Exception e) {}

        // Sign in
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Sign in')]"))).click();
        System.out.println("🔑 Clicked Sign In");
        Thread.sleep(3000);

        // Login
        WebElement email = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("/html/body/div[2]/main/div/div/form/div[1]/input")));
        WebElement pass = driver.findElement(By.xpath("/html/body/div[2]/main/div/div/form/div[2]/input"));
        email.sendKeys("ranbir.kapoor2276@gmail.com");
        pass.sendKeys("ranbir.kapoor2276@gmail.com");
        driver.findElement(By.xpath("/html/body/div[2]/main/div/div/form/input[2]")).click();
        System.out.println("🟢 Submitted login");
        Thread.sleep(5000);

        // Open search page
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("/html/body/div[1]/header/nav/ul/li[2]/a"))).click();
        System.out.println("🧭 Opened Search Page");
        Thread.sleep(3000);

        // Fill job search
        WebElement job = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("/html/body/div[2]/main/div[1]/div/div/form/fieldset[1]/div[2]/div/input")));
        WebElement loc = driver.findElement(
                By.xpath("/html/body/div[2]/main/div[1]/div/div/form/fieldset[1]/div[3]/div/div[2]/div/input"));
        WebElement dist = driver.findElement(
                By.xpath("/html/body/div[2]/main/div[1]/div/div/form/fieldset[1]/div[4]/div/select"));

        job.clear(); job.sendKeys("Nurse Associate");
        loc.clear(); loc.sendKeys("London");
        dist.sendKeys("10 miles");

        System.out.println("✍️ Entered job title, location, distance");

        driver.findElement(
                By.xpath("/html/body/div[2]/main/div[1]/div/div/form/fieldset[3]/div/div[2]/input")).click();
        System.out.println("🔍 Clicked Search");
        Thread.sleep(5000);

        // Apply Filters
        System.out.println("⬇️ Applying filters...");
        applyFilters();
        Thread.sleep(2000);

        // ---------------------------------------------------------
        // NEW UPDATED BLOCK — SCROLL DOWN AND SAVE FIRST JOB
        // ---------------------------------------------------------
        try {
            // Scroll down to job results area
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 800);");
            Thread.sleep(1500);

            By saveFirstJob = By.xpath("/html[1]/body[1]/div[2]/main[1]/div[2]/div[2]/ul[1]/li[1]/div[1]/div[2]/a[1]");

            WebElement saveJobLink = wait.until(ExpectedConditions.presenceOfElementLocated(saveFirstJob));

            // Smooth scroll into view
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
                    saveJobLink
            );
            Thread.sleep(1000);

            // JavaScript click (most reliable for NHS Jobs)
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveJobLink);

            System.out.println("💾 Saved first job successfully");
            Thread.sleep(2000);

        } catch (Exception e) {
            System.out.println("❌ Could not save job: " + e.getMessage());
        }

        // SIGN OUT
        try {
            WebElement signOut = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html[1]/body[1]/div[1]/header[1]/div[1]/div[2]/nav[1]/ul[1]/li[1]/a[2]")
            ));

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
                    signOut
            );
            Thread.sleep(500);

            signOut.click();
            System.out.println("👋 Signed out successfully");

        } catch (Exception e) {
            System.out.println("❌ Could not sign out: " + e.getMessage());
        }

        driver.quit();
        System.out.println("🧹 Closed browser: " + browser.toUpperCase());
        System.out.println("--------------------------------------------------");
    }

    private void applyFilters() throws InterruptedException {
        clickFilter("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[3]/summary");
        clickFilter("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[3]/div/div/div[1]/input");
        clickFilter("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[4]/summary");
        clickFilter("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[4]/div/div/div[1]/input");
        clickFilter("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[5]/summary");
        clickFilter("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[5]/div/div/div[1]/input");
        clickFilter("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[6]/summary");
        clickFilter("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[6]/div/div/div[4]/input");
        clickFilter("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[7]/summary");
        clickFilter("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[7]/div/div/div[1]/input");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("/html/body/div[2]/main/div[2]/div/div/form/input"))).click();

        System.out.println("🟩 Clicked Apply Filters");
    }

    private void clickFilter(String xpath) throws InterruptedException {
        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
                    element
            );
            Thread.sleep(500);
            element.click();
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("❌ Could not click filter: " + xpath + " → " + e.getMessage());
        }
    }
}
