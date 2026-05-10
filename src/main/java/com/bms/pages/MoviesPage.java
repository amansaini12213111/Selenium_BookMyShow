package com.bms.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class MoviesPage {
    WebDriver driver;

    // Locators

    By allMovieCards = By.className("movie-card");
    By movieNames = By.className("movie-name");
    By topRatedRibbons = By.className("ribbon");

    public MoviesPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public int getTotalMovieCount() {
        return driver.findElements(allMovieCards).size();
    }

    public void clickSectionLink(String sectionName) {
        // Find the link in the section bar that matches the text (Recommended, Premieres, etc.)
        driver.findElement(By.linkText(sectionName)).click();
    }

    public boolean isSectionInViewport(String sectionId) {
        WebElement section = driver.findElement(By.id(sectionId));
        // JS check to see if the element has scrolled into view
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "var rect = arguments[0].getBoundingClientRect();" +
                        "return (rect.top >= 0 && rect.bottom <= window.innerHeight);", section);
    }

    public int getRecommendedMovieCount() {
        return driver.findElements(By.cssSelector("#recommended .movie-card")).size();
    }

    public String getFirstMovieTitle() {
        return driver.findElements(movieNames).get(0).getText();
    }

    public boolean hasTopRatedRibbon() {
        return driver.findElement(topRatedRibbons).isDisplayed();
    }
    public void printAllMoviesAndLanguages() {
        // Find all movie cards on the page
        List<WebElement> cards = driver.findElements(allMovieCards);

        System.out.println("--- PRINTING ALL MOVIES AND LANGUAGES ---");
        System.out.println("Total Movies Found: " + cards.size());

        // Loop through each card to extract data
        for (WebElement card : cards) {
            // Find name and language within the scope of the current card
            String name = card.findElement(By.className("movie-name")).getText();
            String lang = card.findElement(By.className("movie-lang")).getText();

            System.out.println("Movie: " + name + " | Language: " + lang);
        }
        System.out.println("------------------------------------------");
    }
}