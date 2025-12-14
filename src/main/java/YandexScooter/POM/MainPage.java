package YandexScooter.POM;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void clickOnQuestion(int index) {
        String questionLocator = String.format("div#accordion__heading-%d.accordion__button", index);
        By questionHeading = By.cssSelector(questionLocator);
        WebElement questionElement = driver.findElement(questionHeading);

        wait.until(ExpectedConditions.visibilityOfElementLocated(questionHeading));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", questionElement);
        wait.until(ExpectedConditions.elementToBeClickable(questionElement));

        questionElement.click();
    }

    public void checkingAnswer(int index, String faqAnswer) {
        String answerLocator = String.format("div#accordion__panel-%d.accordion__panel", index);
        By answerForTheQuestion = By.cssSelector(answerLocator);
        WebElement answer = driver.findElement(answerForTheQuestion);

        wait.until(ExpectedConditions.visibilityOfElementLocated(answerForTheQuestion));

        String answerText = answer.getText();
        Assert.assertEquals(faqAnswer, answerText);
    }
}
