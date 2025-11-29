import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@TestClassOrder(ClassOrderer.OrderAnnotation.class)

public class SpecialTestForCS {

    WebDriver driver = new ChromeDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    private CommunicationServicesPage pageObject;

    @BeforeEach
    void testSetup() {
        pageObject = new CommunicationServicesPage(driver);
        driver.get("https://www.mts.by/");
        WebElement link = driver.findElement(By.xpath("//*[@id=\"cookie-agree\"]"));
        link.click();
        pageObject.setup();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.className("bepaid-iframe")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//app-root//div")));
    }

    @AfterEach
    void testExit() {
        driver.quit();
    }

    @Nested
    @Order(1)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Проверка корректного отображения суммы и номера телефона.")
    public class sumAndNumberCheck {

        @Test
        @Order(1)
        @DisplayName("Проверка суммы")
        void checkoutSumCheck() {
            Assertions.assertEquals("99.99", pageObject.getSumCheck());
            System.out.println("Сумма верна 99.99 = " + pageObject.getSumCheck());
        }

        @Test
        @Order(2)
        @DisplayName("Проверка суммы на кнопке")
        void buttonSumCheck() {
            Assertions.assertEquals("99.99", pageObject.getButtonSum());
            System.out.println("Сумма верна 99.99 = " + pageObject.getButtonSum());
        }

        @Test
        @Order(3)
        @DisplayName("Проверка номера телефона")
        void phoneNumberCheck() {
            Assertions.assertEquals("375297777777", pageObject.getNumberCheck());
            System.out.println("Номер телефона отображается корректно: " + pageObject.getNumberCheck());
        }
    }

    @Nested
    @Order(2)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Проверка плейсхолдеров в незаполненных полях для ввода реквизитов карты.")
    public class placeholderCheck {

        @Test
        @Order(1)
        @DisplayName("Плейсхолдер номера карты")
        void placeholderCardNumber() {
            Assertions.assertEquals("Номер карты", pageObject.getCardNumberCheck());
            System.out.println(pageObject.getCardNumberCheck() + " - ✓");
        }

        @Test
        @Order(2)
        @DisplayName("Плейсхолдер срока действия")
        void placeholderValidityCheck() {
            Assertions.assertEquals("Срок действия", pageObject.getValidityCheck());
            System.out.println(pageObject.getValidityCheck() + " - ✓");
        }

        @Test
        @Order(3)
        @DisplayName("Плейсхолдер CVC")
        void placeholderCVCCheck() {
            Assertions.assertEquals("CVC", pageObject.getCVCCheck());
            System.out.println(pageObject.getCVCCheck() + " - ✓");
        }

        @Test
        @Order(4)
        @DisplayName("Плейсхолдер имени и фамилии")
        void placeholderNameAndSurnameCheck() {
            Assertions.assertEquals("Имя и фамилия на карте", pageObject.getNameAndSurnameCheck());
            System.out.println(pageObject.getNameAndSurnameCheck() + " - ✓");
        }


    }

    @Nested
    @Order(3)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Проверка наличия иконок платёжных систем.")
    public class logosCheck {

        @Test
        @Order(1)
        @DisplayName("Проверка наличия Visa")
        void visaCheck() {
            Assertions.assertTrue(pageObject.getVisaCheck());
            System.out.println("Иконка платежной системы Visa присутствует - ✓");
        }

        @Test
        @Order(2)
        @DisplayName("Проверка наличия Mastercard")
        void masterCardCheck() {
            Assertions.assertTrue(pageObject.getMasterCardCheck());
            System.out.println("Иконка платежной системы Mastercard присутствует - ✓");
        }

        @Test
        @Order(3)
        @DisplayName("Проверка наличия Belkart")
        void belkartCheck() {
            Assertions.assertTrue(pageObject.getBelkartCheck());
            System.out.println("Иконка платежной системы Belkart присутствует - ✓");
        }

        @Test
        @Order(4)
        @DisplayName("Проверка наличия Maestro и Mir")
        void maestroMirCheck() {
            Assertions.assertTrue(pageObject.getMaestroCheck() || pageObject.getMirCheck());
            System.out.println("Иконки платежных систем Maestro и Mir присутствует - ✓");
        }

    }
}
