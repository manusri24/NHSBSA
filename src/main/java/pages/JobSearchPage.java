package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class JobSearchPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public JobSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.js = (JavascriptExecutor) driver;
    }

    // ---------------------------
    // Locators
    // ---------------------------
    private By jobTitleInput = By.xpath("/html/body/div[2]/main/div[1]/div/div/form/fieldset[1]/div[2]/div/input");
    private By locationInput = By.xpath("/html/body/div[2]/main/div[1]/div/div/form/fieldset[1]/div[3]/div/div[2]/div/input");
    private By distanceSelect = By.xpath("/html/body/div[2]/main/div[1]/div/div/form/fieldset[1]/div[4]/div/select");
    private By searchButton = By.xpath("/html/body/div[2]/main/div[1]/div/div/form/fieldset[3]/div/div[2]/input");

    // Filters
    private By workingPatternSummary = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[3]/summary");
    private By fullTimeCheckbox = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[3]/div/div/div[1]/input");

    private By contractTypeSummary = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[4]/summary");
    private By permanentCheckbox = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[4]/div/div/div[1]/input");

    private By staffGroupSummary = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[5]/summary");
    private By additionalClinicalServicesCheckbox = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[5]/div/div/div[1]/input");

    private By payRangeSummary = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[6]/summary");
    private By payRange30to40k = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[6]/div/div/div[4]/input");

    private By nhsPayGradesSummary = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[7]/summary");
    private By band2Checkbox = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/fieldset[1]/details[7]/div/div/div[1]/input");

    private By applyFiltersButton = By.xpath("/html/body/div[2]/main/div[2]/div/div/form/input");

    // ---------------------------
    // Actions
    // ---------------------------
    public void enterJobTitle(String job) {
        WebElement jobInput = wait.until(ExpectedConditions.presenceOfElementLocated(jobTitleInput));
        jobInput.clear();
        jobInput.sendKeys(job);
    }

    public void enterLocation(String location) {
        WebElement locInput = wait.until(ExpectedConditions.presenceOfElementLocated(locationInput));
        locInput.clear();
        locInput.sendKeys(location);
    }

    public void selectDistance(String distance) {
        WebElement dist = wait.until(ExpectedConditions.presenceOfElementLocated(distanceSelect));
        dist.sendKeys(distance);
    }

    public void clickSearch() throws InterruptedException {
        driver.findElement(searchButton).click();
        Thread.sleep(5000); // Pause to allow results to load
    }

    // Helper to click checkboxes with scrolling
    private void clickCheckbox(By summary, By checkbox) throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(summary)).click();
        Thread.sleep(1000);
        WebElement cb = wait.until(ExpectedConditions.presenceOfElementLocated(checkbox));
        js.executeScript("arguments[0].scrollIntoView(true);", cb);
        Thread.sleep(500);
        try {
            cb.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", cb);
        }
        Thread.sleep(500);
    }

    public void selectFullTime() throws InterruptedException {
        clickCheckbox(workingPatternSummary, fullTimeCheckbox);
    }

    public void selectPermanent() throws InterruptedException {
        clickCheckbox(contractTypeSummary, permanentCheckbox);
    }

    public void selectAdditionalClinicalServices() throws InterruptedException {
        clickCheckbox(staffGroupSummary, additionalClinicalServicesCheckbox);
    }

    public void selectPayRange30to40k() throws InterruptedException {
        clickCheckbox(payRangeSummary, payRange30to40k);
    }

    public void selectBand2() throws InterruptedException {
        clickCheckbox(nhsPayGradesSummary, band2Checkbox);
    }

    public void clickApplyFilters() throws InterruptedException {
        WebElement applyBtn = wait.until(ExpectedConditions.elementToBeClickable(applyFiltersButton));
        js.executeScript("arguments[0].scrollIntoView(true);", applyBtn);
        Thread.sleep(500);
        applyBtn.click();
        Thread.sleep(3000);
    }
}
