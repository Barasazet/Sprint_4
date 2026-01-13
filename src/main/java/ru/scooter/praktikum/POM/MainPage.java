package ru.scooter.praktikum.POM;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    public  final String url = "https://qa-scooter.praktikum-services.ru/";
    private WebDriver driver;
    private WebDriverWait wait;
    private String questionLocator = "div#accordion__heading-%d.accordion__button";
    private String answerLocator = "div#accordion__panel-%d.accordion__panel";

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public By getQuestionLocator(int index){
        String locator = String.format(questionLocator, index);
        return By.cssSelector(locator);
    }//Вспомогательный метод для получения локатора Вопроса
    public By getAnswerLocator(int index) {
        String locator = String.format(answerLocator, index);
        return By.cssSelector(locator);
    }//Вспомогательный метод для получения локатора Ответа

    public void clickOnQuestion(int index) {
        WebElement questionElement = driver.findElement(getQuestionLocator(index));

        wait.until(ExpectedConditions.visibilityOfElementLocated(getQuestionLocator(index)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", questionElement);
        wait.until(ExpectedConditions.elementToBeClickable(questionElement));

        questionElement.click();
    }
    public void checkingAnswer(int index, String faqAnswer) {
        WebElement answer = driver.findElement(
                getAnswerLocator(index));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                getAnswerLocator(index)));

        String answerText = answer.getText();
        Assert.assertEquals(faqAnswer, answerText);
    }

}
