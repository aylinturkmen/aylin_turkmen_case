package org.insider.utils;

import lombok.Getter;
import org.insider.pages.CareerPage;
import org.insider.pages.HomePage;
import org.insider.pages.JobsLeverPage;

@Getter
public class Pages {

    private final HomePage homePage = new HomePage();
    private final CareerPage careerPage = new CareerPage();
    private final JobsLeverPage jobsLeverPage = new JobsLeverPage();

}
