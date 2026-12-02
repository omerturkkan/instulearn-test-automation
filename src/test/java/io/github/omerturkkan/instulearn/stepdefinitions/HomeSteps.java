package io.github.omerturkkan.instulearn.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.omerturkkan.instulearn.pages.HomePage;

import static org.assertj.core.api.Assertions.assertThat;

public class HomeSteps {

    private final HomePage homePage = new HomePage();

    @Given("the user is on the home page")
    public void theUserIsOnTheHomePage() {
        homePage.open();
    }

    @Then("the user should be on the home page")
    public void theUserShouldBeOnTheHomePage() {
        assertThat(homePage.isOnHomePage())
                .as("The user should be on the home page")
                .isTrue();
    }

    @Then("the home body heading should be {string}")
    public void theHomeBodyHeadingShouldBe(String expectedHeading) {
        assertThat(homePage.getHeroHeadingText())
                .as("Hero heading text on the home page")
                .isEqualTo(expectedHeading);
    }

    @When("the user searches for {string} in the home body section")
    public void theUserSearchesForInTheHomeBodySection(String keyword) {
        homePage.searchInHero(keyword);
    }
}
