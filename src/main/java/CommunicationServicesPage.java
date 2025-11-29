import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CommunicationServicesPage {
    private WebDriver driver;
    private Actions builder;

    public void setup() {
        builder
                .moveToElement(driver.findElement(By.id("connection-phone")))
                .click()
                .sendKeys("297777777")
                .moveToElement(driver.findElement(By.id("connection-sum")))
                .click()
                .sendKeys("99.99")
                .moveToElement(driver.findElement(By.id("connection-email")))
                .click()
                .sendKeys("test@gamil.com")
                .moveToElement(driver.findElement(By.className("button__default")))
                .click()
                .build()
                .perform();
    }

    //Сумма и сумма на кнопке и номера телефона

    @FindBy(xpath = "//app-payment-container//span[1]")
    private WebElement sumCheck;

    @FindBy(xpath = "//app-card-page//button/span")
    private WebElement buttonSum;

    @FindBy(xpath = "//app-payment-container/section/div/div/div[2]/span")
    private WebElement numberCheck;

    //Проверка плейсхолдеров вода реквезитов карты

    @FindBy(xpath = "//app-payment-container//div[1]/label")
    private WebElement cardNumberCheck;

    @FindBy(xpath = "//app-payment-container//div[2]//label")
    private WebElement validityCheck;

    @FindBy(xpath = "//app-payment-container//div[3]//label")
    private WebElement cvcCheck;

    @FindBy(xpath = "//app-payment-container//div[1]/div[3]//label")
    private WebElement nameAndSurnameCheck;

    //Проверка наличия иконок платёжных систем

    @FindBy(xpath = "//app-payment-container//img[1]")
    private WebElement visaCheck;

    @FindBy(xpath = "//app-payment-container//img[2]")
    private WebElement masterCardCheck;

    @FindBy(xpath = "//app-payment-container//img[3]")
    private WebElement belkartCheck;

    @FindBy(xpath = "//app-payment-container//div[2]//img[1]")
    private WebElement maestroCheck;

    @FindBy(xpath = "//app-payment-container//div[2]//img[2]")
    private WebElement mirCheck;

    //Сумма и сумма на кнопке и номера телефона

    public String getSumCheck() {
        return sumCheck.getText().substring(0, 5);
    }

    public String getButtonSum() {
        return buttonSum.getText().substring(9, 14);
    }

    public String getNumberCheck() {
        return numberCheck.getText().substring(27);
    }

    //Проверка плейсхолдеров вода реквезитов карты

    public String getCardNumberCheck() {
        return cardNumberCheck.getText();
    }

    public String getValidityCheck() {
        return validityCheck.getText();
    }

    public String getCVCCheck() {
        return cvcCheck.getText();
    }

    public String getNameAndSurnameCheck() {
        return nameAndSurnameCheck.getText();
    }

    //Проверка наличия иконок платёжных систем

    public boolean getVisaCheck() {
        return visaCheck.isDisplayed();
    }

    public boolean getMasterCardCheck() {
        return masterCardCheck.isDisplayed();
    }

    public boolean getBelkartCheck() {
        return belkartCheck.isDisplayed();
    }

    public boolean getMaestroCheck() {
        return maestroCheck.isDisplayed();
    }

    public boolean getMirCheck() {
        return mirCheck.isDisplayed();
    }

    public CommunicationServicesPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver;
        this.builder = new Actions(driver);
    }
}
