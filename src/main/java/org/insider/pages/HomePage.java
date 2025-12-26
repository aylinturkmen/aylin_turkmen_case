package org.insider.pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@Log4j2
public class HomePage extends BasePage {

    @FindBy(css = ".header-logo a")
    private WebElement logo;

    @FindBy(css = "div.footer-logo-light img")
    private WebElement footerLogo;

    public boolean isLogoDisplayed() {
        log.info("Checking if logo is displayed");
        return isDisplayed(logo);
    }

    public boolean isFooterLogoDisplayed() {
        log.info("Scrolling to footer and checking logo");
        actions.scrollToElement(footerLogo).perform();
        return isDisplayed(footerLogo);
    }

}
