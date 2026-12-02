package io.github.omerturkkan.instulearn.pages;

import io.github.omerturkkan.instulearn.utilities.ConfigReader;
import io.github.omerturkkan.instulearn.utilities.DriverManager;
import io.github.omerturkkan.instulearn.utilities.WaitHelper;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private static final By HERO_HEADING = By.cssSelector("section.slider-hero-section2 h1");
    private static final By HERO_SEARCH_INPUT = By.cssSelector(".slider-search input[name='search']");
    private static final By HERO_SEARCH_BUTTON = By.cssSelector(".slider-search button[type='submit']");

    public void open() {
        String homePageUrl = ConfigReader.get("base.url");
        log.info("Opening home page: {}", homePageUrl);
        DriverManager.getDriver().get(homePageUrl);
    }

    public boolean isOnHomePage() {
        return WaitHelper.waitForUrlToBe(ConfigReader.get("base.url") + "/");
    }

    public String getHeroHeadingText() {
        return WaitHelper.waitForVisibility(HERO_HEADING).getText();
    }

    public void searchInHero(String keyword) {
        type(HERO_SEARCH_INPUT, keyword);
        click(HERO_SEARCH_BUTTON);
    }
}
