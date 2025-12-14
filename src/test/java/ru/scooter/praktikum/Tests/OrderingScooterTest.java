package ru.scooter.praktikum.Tests;
import ru.scooter.praktikum.POM.OrderPage;
import org.junit.*;
import org.openqa.selenium.WebDriver;

public class OrderingScooterTest {

    @Rule
    public DriverFactory factory = new DriverFactory();

    // Для запуска на драйвере Firefox прописать в терминале(alt+F12) - "mvn clean test -Dbrowser=firefox"
    @Test
    public void orderByBottomButtonOrderTest(){
        WebDriver driver = factory.getDriver();
        OrderPage orderPage = new OrderPage(driver);

        orderPage.clickOnBottomOrderButton();
        orderPage.setName("Стэпан");
        orderPage.setSurname("Шоколадкин");
        orderPage.setAddress("г.Москва, ул.Пушкина, д.69");
        orderPage.setMetroStation("Алтуф");
        orderPage.setPhoneNumber("88005553535");
        orderPage.clickOnNextButton();
        orderPage.setDateForOrder("30.12.25");
        orderPage.setDuration("трое суток");
        orderPage.clickCheckBoxForBlackColor();
        orderPage.confirmingOrder();
        Assert.assertTrue(orderPage.isOrderConfirmed());
    }

    @Test
    public void orderByTopButtonOrderTest(){
        WebDriver driver = factory.getDriver();
        OrderPage orderPage = new OrderPage(driver);

        orderPage.clickOnTopOrderButton();
        orderPage.setName("Стэпан");
        orderPage.setSurname("Шоколадкин");
        orderPage.setAddress("г.Москва, ул.Пушкина, д.69");
        orderPage.setMetroStation("Алтуф");
        orderPage.setPhoneNumber("88005553535");
        orderPage.clickOnNextButton();
        orderPage.setDateForOrder("30.12.25");
        orderPage.setDuration("трое суток");
        orderPage.clickCheckBoxForBlackColor();
        orderPage.confirmingOrder();
        Assert.assertTrue(orderPage.isOrderConfirmed());
    }
}

