import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

@TestClassOrder(ClassOrderer.OrderAnnotation.class)

public class MTS_PageObject_Test {

    WebDriver driver = new ChromeDriver();
    private BasePage pageObject;

    @BeforeEach
    void testSetup() {
        pageObject = new BasePage(driver);
        driver.get("https://www.mts.by/");
        WebElement link = driver.findElement(By.xpath("//*[@id=\"cookie-agree\"]"));
        link.click();
    }

    @AfterEach
    void testExit() {
        driver.quit();
    }

    @Nested
    @Order(1)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Проверка плейсхолдеров во вкладке 'Услуги связи'")
    public class communicationServicesPlaceholderCheck {

        @Test
        @Order(1)
        @DisplayName("Плейсхолдер номера телефона")
        void numberCheck() {
            Assertions.assertEquals("Номер телефона", pageObject.getPlaceholderNumberCS());
            System.out.println(pageObject.getPlaceholderNumberCS() + " - ✓");
        }

        @Test
        @Order(2)
        @DisplayName("Плейсхолдер суммы")
        void sumCheck() {
            Assertions.assertEquals("Сумма", pageObject.getPlaceholderSumCS());
            System.out.println(pageObject.getPlaceholderSumCS() + " - ✓");
        }

        @Test
        @Order(3)
        @DisplayName("Плейсхолдер эл. почты")
        void eMailCheck() {
            Assertions.assertEquals("E-mail для отправки чека", pageObject.getPlaceholderEmailCS());
            System.out.println(pageObject.getPlaceholderEmailCS() + " - ✓");
        }
    }

    @Nested
    @Order(2)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Проверка плейсхолдеров во вкладке 'Домашний интернет'")
    public class homeInternetPlaceholderCheck {

        @Test
        @Order(1)
        @DisplayName("Плейсхолдер номера телефона")
        void numberCheck() {
            Assertions.assertEquals("Номер абонента", pageObject.getPlaceholderNumberHI());
            System.out.println(pageObject.getPlaceholderNumberHI() + " - ✓");
        }

        @Test
        @Order(2)
        @DisplayName("Плейсхолдер суммы")
        void sumCheck() {
            Assertions.assertEquals("Сумма", pageObject.getPlaceholderSumHI());
            System.out.println(pageObject.getPlaceholderSumHI() + " - ✓");
        }

        @Test
        @Order(3)
        @DisplayName("Плейсхолдер эл. почты")
        void eMailCheck() {
            Assertions.assertEquals("E-mail для отправки чека", pageObject.getPlaceholderEmailHI());
            System.out.println(pageObject.getPlaceholderEmailHI() + " - ✓");
        }
    }

    @Nested
    @Order(3)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Проверка плейсхолдеров во вкладке 'Рассрочка'")
    public class instalmentPlaceholderCheck {

        @Test
        @Order(1)
        @DisplayName("Плейсхолдер номера счета")
        void accountNumberPlaceholderCheck() {
            Assertions.assertEquals("Номер счета на 44", pageObject.getPlaceholderAccountI());
            System.out.println(pageObject.getPlaceholderAccountI() + " - ✓");
        }

        @Test
        @Order(1)
        @DisplayName("Плейсхолдер суммы")
        void accountSumPlaceholderCheck() {
            Assertions.assertEquals("Сумма", pageObject.getPlaceholderSumI());
            System.out.println(pageObject.getPlaceholderSumI() + " - ✓");
        }

        @Test
        @Order(1)
        @DisplayName("Плейсхолдер эл. почты")
        void accountEmailPlaceholderCheck() {
            Assertions.assertEquals("E-mail для отправки чека", pageObject.getPlaceholderEmailI());
            System.out.println(pageObject.getPlaceholderEmailI() + " - ✓");
        }
    }

    @Nested
    @Order(4)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Проверка плейсхолдеров во вкладке 'Задолженность'")
    public class deptPlaceholderCheck {

        @Test
        @Order(1)
        @DisplayName("Плейсхолдер номера счета")
        void accountNumberPlaceholderCheck() {
            Assertions.assertEquals("Номер счета на 2073", pageObject.getPlaceholderAccountD());
            System.out.println(pageObject.getPlaceholderAccountD() + " - ✓");
        }

        @Test
        @Order(1)
        @DisplayName("Плейсхолдер суммы")
        void accountSumPlaceholderCheck() {
            Assertions.assertEquals("Сумма", pageObject.getPlaceholderSumD());
            System.out.println(pageObject.getPlaceholderSumD() + " - ✓");
        }

        @Test
        @Order(1)
        @DisplayName("Плейсхолдер эл. почты")
        void accountEmailPlaceholderCheck() {
            Assertions.assertEquals("E-mail для отправки чека", pageObject.getPlaceholderEmailD());
            System.out.println(pageObject.getPlaceholderEmailD() + " - ✓");
        }
    }
}