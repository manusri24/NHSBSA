# NHSBSA Functional Acceptance Test Suite

## 📘 Project Overview
This project automates the **Functional Acceptance** testing for the NHS Jobs website search functionality.  
It is designed using **Java 21**, **Selenium 4**, and **Cucumber (BDD)**, and executes on both **Chrome** and **Firefox** browsers without requiring local WebDriver binaries — thanks to WebDriverManager.

**User Story:**
> As a jobseeker on the NHS Jobs website  
> I want to search for a job with my preferences  
> So that I can get recently posted job results

**Acceptance Criteria:**
> Given I am a jobseeker on NHS Jobs website  
> When I put my preferences into the Search functionality  
> Then I should get a list of jobs that match my preferences  
> And sort my search results with the newest Date Posted

---

## 🧪 Functional Test Flow
1. Open NHS Jobs website ([https://www.jobs.nhs.uk/candidate/search](https://www.jobs.nhs.uk/candidate/search))
2. Accept analytics cookies
3. Click on **Sign In**
4. Log in with a demo account (email & password)
5. Navigate to **Search Jobs**
6. Enter Job Title, Location, and Distance preferences
7. Click on **Search**
8. Validate that results are displayed
9. Sign out successfully

---

## 🧰 Tech Stack

| Component | Technology Used |
|------------|----------------|
| Language | Java 21 |
| Build Tool | Maven |
| Test Framework | Cucumber (BDD) |
| UI Automation | Selenium 4 |
| Driver Management | WebDriverManager |
| Reporting | Cucumber HTML Reports |
| Browsers | Chrome, Firefox |

---

## ⚙️ Project Structure

