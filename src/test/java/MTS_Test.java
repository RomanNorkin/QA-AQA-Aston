import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class MTS_Test {

    WebDriver driver = new ChromeDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @BeforeEach
    void testSetup() {
        driver.get("https://www.mts.by/");
        WebElement link = driver.findElement(By.xpath("//*[@id=\"cookie-agree\"]"));
        link.click();
    }

    @AfterEach
    void testExit() {
        driver.quit();
    }

    @Test
    @Order(1)
    @DisplayName("Проверка названия блока «Онлайн пополнение без комиссии»")
    public void blockNameVerification() {

        WebElement text = driver.findElement(By.xpath("//*[@id=\"pay-section\"]//h2"));
        Assertions.assertEquals(text.getText(), "Онлайн пополнение\n" + "без комиссии");

        System.out.println("Тест 1, результаты.\n\nНазвание указанного блока соответствует ожидаемому:\n" + text.getText());

    }

    @Test
    @Order(2)
    @DisplayName("Проверка наличия логотипов платежных систем")
    public void paymentLogoVerification() {

        WebElement logos = driver.findElement(By.xpath("//*[@id=\"pay-section\"]//li[1]/img"));
        String altText = logos.getAttribute("alt");
        Assertions.assertEquals(altText, "Visa");

        System.out.println("\nТест 2, результаты.\n\n" + altText);

        logos = driver.findElement(By.xpath("//*[@id=\"pay-section\"]//li[2]/img"));
        altText = logos.getAttribute("alt");
        Assertions.assertEquals(altText, "Verified By Visa");

        System.out.println(altText);

        logos = driver.findElement(By.xpath("//*[@id=\"pay-section\"]//li[3]/img"));
        altText = logos.getAttribute("alt");
        Assertions.assertEquals(altText, "MasterCard");

        System.out.println(altText);

        logos = driver.findElement(By.xpath("//*[@id=\"pay-section\"]//li[4]/img"));
        altText = logos.getAttribute("alt");
        Assertions.assertEquals(altText, "MasterCard Secure Code");

        System.out.println(altText);

        logos = driver.findElement(By.xpath("//*[@id=\"pay-section\"]//li[5]/img"));
        altText = logos.getAttribute("alt");
        Assertions.assertEquals(altText, "Белкарт");

        System.out.println(altText);

    }

    @Test
    @Order(3)
    @DisplayName("Проверка ссылки «Подробнее о сервисе»")
    public void linkCheck() {

        WebElement link = driver.findElement(By.xpath("//*[@id=\"pay-section\"]//a"));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"pay-section\"]//a")));
        link.click();
        Assertions.assertTrue(driver.getCurrentUrl().contains("poryadok-oplaty-i-bezopasnost-internet-platezhey"));
        System.out.println("\nТест 3, результаты.\n\nссылка <Подробнее о сервисе> работает исправно.");

    }

    @Test
    @Order(4)
    @DisplayName("Заполнение полей и проверка кнопки «Продолжить»")
    public void fillFieldsAndContinueCheck() {

        WebElement number = driver.findElement(By.id("connection-phone"));
        number.click();
        number.sendKeys("297777777");

        WebElement sum = driver.findElement(By.id("connection-sum"));
        sum.click();
        sum.sendKeys("99");

        WebElement email = driver.findElement(By.id("connection-email"));
        email.click();
        email.sendKeys("test@gamil.com");

        WebElement commit = driver.findElement(By.className("button__default"));
        commit.click();

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.className("bepaid-iframe")));
        wait.until(ExpectedConditions.elementToBeClickable(By.className("ng-star-inserted")));

        WebElement frameCheck = driver.findElement(By.id("gpay-button-online-api-id"));
        Assertions.assertTrue(frameCheck.isDisplayed());

        System.out.println("\nТест 4, резултаты.\n\nВсе поля заполнены корректно\nКнопка <Продолжить> работает исправно.");

    }

}

