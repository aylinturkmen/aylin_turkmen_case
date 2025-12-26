package org.insider.pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.Random;

@Log4j2
public class CareerPage extends BasePage {

    @FindBy(id = "wt-cli-accept-all-btn")
    private WebElement acceptCookiesButton;

    @FindBy(css = "h1.big-title")
    private WebElement qaTitleText;

    @FindBy(css = ".button-group.d-flex.flex-row")
    private WebElement qaJobsButton;

    @FindBy(id = "filter-by-location")
    private WebElement locationDropdownMenu;

    @FindBy(id = "filter-by-department")
    private WebElement departmentDropdownMenu;

    @FindBy(id = "jobs-list")
    private List<WebElement> jobList;

    @FindBy(css = "a.btn.btn-navy")
    private List<WebElement> viewRole;

    @FindBy(css = "p.position-title.font-weight-bold")
    private List<WebElement> positionTitle;

    @FindBy(css = "span.position-department")
    private List<WebElement> departmentTitle;

    @FindBy(css = "div.position-location")
    private List<WebElement> locationTitle;

    @FindBy(css = "p.no-job-result")
    private WebElement noPositionsAvailable;

    public void clickAcceptCookies() {
        log.info("Clicking accept cookies button");
        click(acceptCookiesButton);
    }

    public boolean isQaTitleDisplayed() {
        log.info("Checking if QA title is displayed");
        return isDisplayed(qaTitleText);
    }

    public void clickQaJobsButton() {
        log.info("Clicking QA jobs button");
        click(qaJobsButton);
        waitForPageToLoad();
    }

    public void switchToNewTab() {
        if (viewRole.size() > 1) {
            int randomIndex = new Random().nextInt(viewRole.size());
            log.info("Clicking random view role (index: {}) and switching to new tab", randomIndex);
            click(viewRole.get(randomIndex));
        } else {
            log.info("Clicking view role and switching to new tab");
            click(viewRole.get(0));
        }
        switchToNewWindow();
    }

    public void filterJobs(String department, String location) {

        log.info("Filtering jobs by Department: {} and Location: {}", department, location);
        selectFromDropdown(departmentDropdownMenu, department);
        selectFromDropdown(locationDropdownMenu, location);
        waitForPageToLoad();
        waitForJobListToUpdate(location);
    }

    private void selectFromDropdown(WebElement dropdown, String value) {
        waitForClickable(dropdown);
        Select select = new Select(dropdown);
        wait.until(driver -> select.getOptions().size() > 2);
        select.selectByVisibleText(value);
        wait.until(driver -> select.getFirstSelectedOption().getText().equals(value));
    }

    private void waitForJobListToUpdate(String expectedLocation) {
        wait.until(driver -> {
            if (locationTitle.isEmpty()) return false;
            for (WebElement loc : locationTitle) {
                if (!loc.getText().contains(expectedLocation)) return false;
            }
            return true;
        });
    }

    public boolean isJobListNotEmpty() {
        log.info("Checking if job list is not empty");
        if (jobList.isEmpty()) {
            log.warn(noPositionsAvailable.getText());
            return false;
        }
        return true;
    }

    public boolean verifyAllPositionsContain(String expected) {
        log.info("Checking if all positions contain: {}", expected);
        return wait.until(driver -> {
            for (WebElement title : positionTitle) {
                if (!title.getText().contains(expected)) {
                    return false;
                }
            }
            return true;
        });
    }

    public boolean verifyAllDepartmentsContain(String expected) {
        log.info("Checking if all departments contain: {}", expected);
        return wait.until(driver -> {
            for (WebElement title : departmentTitle) {
                if (!title.getText().contains(expected)) {
                    return false;
                }
            }
            return true;
        });
    }

    public boolean verifyAllLocationsContain(String expected) {
        log.info("Checking if all locations contain: {}", expected);
        return wait.until(driver -> {
            for (WebElement title : locationTitle) {
                if (!title.getText().contains(expected)) {
                    return false;
                }
            }
            return true;
        });
    }

}
