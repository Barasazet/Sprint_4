package ru.scooter.praktikum.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    private By orderTopButton = By.xpath(".//button[@class='Button_Button__ra12g']");//Кнопка "Заказать" наверху страницы
    private By orderBottomButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");//Кнопка "Заказать" внизу страницы
    private By nameField = By.cssSelector(".Input_Input__1iN_Z.Input_Responsible__1jDKN[placeholder='* Имя']"); //1 форма заказа. Поле "Имя"
    private By surnameField = By.cssSelector(".Input_Input__1iN_Z.Input_Responsible__1jDKN[placeholder='* Фамилия']"); //1 форма заказа. Поле "Фамилия"
    private By addressField = By.cssSelector(".Input_Input__1iN_Z.Input_Responsible__1jDKN[placeholder='* Адрес: куда привезти заказ'"); //1 форма заказа. Поле "Адрес: куда привезти заказ"
    private By metroField = By.cssSelector(".select-search__input");//1 форма заказа. Поле "Станция метро"
    private By chooseMetroStation = By.cssSelector(".select-search__select");//1 форма заказа. Поле "Станция метро". Выбор элемента из выпадающего списка
    private By phoneNumberField = By.cssSelector(".Input_Input__1iN_Z.Input_Responsible__1jDKN[placeholder='* Телефон: на него позвонит курьер']"); //1 форма заказа. Поле "Телефон"
    private By nextStepOrderButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM"); //1 форма заказа. Кнопка "Далее"
    private By dateForOrderField = By.cssSelector(".Input_Input__1iN_Z.Input_Responsible__1jDKN[placeholder='* Когда привезти самокат']");//2 форма заказа. Поле "Когда привезти самокат"
    private By checkBoxForBlackColor = By.cssSelector(".Checkbox_Input__14A2w[id='black']");//2 форма заказа. Чекбокс "черный жемчуг"
    private By finalOrderButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");//2 форма заказа. Кнопка "Заказать"
    private By confirmYesButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Да']");//Форма подтверждения заказа. Кнопка "Да"
    private By completedOrderWindow = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Посмотреть статус']");//Окно "Заказ оформлен". Кнопка "Посмотреть статус"
    private By rentPeriod = By.cssSelector(".Dropdown-arrow");//Поле срок аренды
    private By acceptCookieButton = By.cssSelector(".App_CookieButton__3cvqF"); //Кнопка принятия куки

    public void clickOnTopOrderButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(acceptCookieButton)) ;
        wait.until(ExpectedConditions.elementToBeClickable(acceptCookieButton));
        driver.findElement(acceptCookieButton).click();
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(orderTopButton));
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderTopButton));
        driver.findElement(orderTopButton).click();
    }

    public void setName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
        driver.findElement(nameField).sendKeys(name);
    }

    public void setSurname(String surname) {
        driver.findElement(surnameField).sendKeys(surname);
    }

    public void setAddress(String address) {
        wait.until(ExpectedConditions.elementToBeClickable(addressField));
        driver.findElement(addressField).sendKeys(address);
    }

    public void setMetroStation(String metroStation) {
        driver.findElement(metroField).click();
        driver.findElement(metroField).sendKeys(metroStation);
        wait.until(ExpectedConditions.elementToBeClickable(chooseMetroStation));
        driver.findElement(chooseMetroStation).click();
    }

    public void setPhoneNumber(String phoneNumber) {
        driver.findElement(phoneNumberField).sendKeys(phoneNumber);
    }

    public void clickOnNextButton() {
        wait.until(ExpectedConditions.elementToBeClickable(nextStepOrderButton));
        driver.findElement(nextStepOrderButton).click();
    }

    public void setDateForOrder(String date) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dateForOrderField));
        driver.findElement(dateForOrderField).sendKeys(date);

    }

    public void setDuration(String period) {
        String rentPeriodLocator = String.format(".//div[@class='Dropdown-option' and text()='%s']", period);
        By dropDownMenuOption = By.xpath(rentPeriodLocator);
        driver.findElement((rentPeriod)).click();
        wait.until(ExpectedConditions.elementToBeClickable(dropDownMenuOption));
        driver.findElement(dropDownMenuOption).click();
    }
    public void clickCheckBoxForBlackColor() {
        driver.findElement(checkBoxForBlackColor).click();
    }
    public void confirmingOrder() {
        driver.findElement(finalOrderButton).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmYesButton)); //использовал кнопку "Посмотреть статус" как подтверждение тог, что заказ оформлен
        driver.findElement(confirmYesButton).click();
    }
    public boolean isOrderConfirmed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(completedOrderWindow));
        return driver.findElement(completedOrderWindow).isDisplayed();
    }
    public void clickOnBottomOrderButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(acceptCookieButton)) ;
        wait.until(ExpectedConditions.elementToBeClickable(acceptCookieButton));
        driver.findElement(acceptCookieButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderBottomButton)) ;
        driver.findElement(orderBottomButton).click();
    }
}
