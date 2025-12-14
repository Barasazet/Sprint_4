package ru.scooter.praktikum.Tests;
import ru.scooter.praktikum.POM.MainPage;
import org.junit.rules.ExternalResource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory extends ExternalResource {
    private static WebDriver driver;
    MainPage mainpage = new MainPage(driver);


    public WebDriver getDriver() {
        return driver;
    }
    public void initDriver() {
        if("firefox".equals(System.getProperty("browser"))){
            startFirefox();
        }else{
            startChrome();
        }
    }

    private void startChrome() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox","--headless","--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(mainpage.url);

    }

    private void startFirefox() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.setCapability("acceptInsecureCerts", true);


        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
        driver.get(mainpage.url);
    }

    @Override
    protected void before(){
        initDriver();
    }
    protected void after(){
        driver.quit();
    }
}
