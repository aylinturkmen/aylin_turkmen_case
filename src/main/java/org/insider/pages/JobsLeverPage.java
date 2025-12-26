package org.insider.pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@Log4j2
public class JobsLeverPage extends BasePage {

    @FindBy(xpath = "//div[@class='posting-headline']")
    private WebElement headlineText;

    @FindBy(css = ".postings-btn-wrapper a.postings-btn")
    private WebElement applyForThisJobButton;

    public boolean isHeadlineTextDisplayed() {
        log.info("Checking if headline text is displayed");
        return isDisplayed(headlineText);
    }

    public boolean isApplyForThisJobButtonDisplayed() {
        log.info("Checking if apply button is displayed");
        return isDisplayed(applyForThisJobButton);
    }

}
