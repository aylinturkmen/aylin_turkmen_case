package org.insider.tests;

import lombok.extern.log4j.Log4j2;
import org.insider.utils.BrowserUtils;
import org.testng.annotations.Test;

import static org.insider.utils.ExtentReportManager.logInfo;
import static org.testng.Assert.assertTrue;

@Log4j2
public class InsiderQAJobsFlowTest extends BaseTest {

    private static final String POSITION = "Quality Assurance";
    private static final String DEPARTMENT = "Quality Assurance";
    private static final String LOCATION = "Istanbul, Turkiye";

    @Test(description = "Verify QA jobs flow: Homepage validation, Job filtering, and Lever page redirect")
    public void testQAJobsFlow() {

        BrowserUtils.navigateTo("url.insider");
        pages.getHomePage().waitForPageToLoad();
        assertTrue(pages.getHomePage().isLogoDisplayed());
        assertTrue(pages.getHomePage().isFooterLogoDisplayed());
        logInfo("Insider home page is opened and main blocks are loaded");

        BrowserUtils.navigateTo("url.career");
        pages.getCareerPage().waitForPageToLoad();
        pages.getCareerPage().clickAcceptCookies();
        assertTrue(pages.getCareerPage().isQaTitleDisplayed());
        logInfo("Navigated to Careers - Quality Assurance page successfully");

        pages.getCareerPage().clickQaJobsButton();
        pages.getCareerPage().filterJobs(DEPARTMENT, LOCATION);
        assertTrue(pages.getCareerPage().isJobListNotEmpty());
        logInfo("Filtered QA jobs by location and department, job list is present");

        assertTrue(pages.getCareerPage().verifyAllPositionsContain(POSITION));
        assertTrue(pages.getCareerPage().verifyAllDepartmentsContain(DEPARTMENT));
        assertTrue(pages.getCareerPage().verifyAllLocationsContain(LOCATION));
        logInfo("All jobs contain correct Position, Department and Location");

        pages.getCareerPage().switchToNewTab();
        assertTrue(BrowserUtils.urlContains("lever"));
        assertTrue(pages.getJobsLeverPage().isHeadlineTextDisplayed());
        assertTrue(pages.getJobsLeverPage().isApplyForThisJobButtonDisplayed());
        logInfo("Clicked View Role and verified redirect to Lever page");
    }

}
