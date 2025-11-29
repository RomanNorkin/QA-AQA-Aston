import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BasePage {

    //Услуги связи

    @FindBy(xpath = "//*[@id=\"connection-phone\"]")
    private WebElement placeholderNumberCS;

    @FindBy(xpath = "//*[@id=\"connection-sum\"]")
    private WebElement placeholderSumCS;

    @FindBy(xpath = "//*[@id=\"connection-email\"]")
    private WebElement placeholderEmailCS;

    //Домашний интернет

    @FindBy(xpath = "//*[@id=\"internet-phone\"]")
    private WebElement placeholderNumberHI;

    @FindBy(xpath = "//*[@id=\"internet-sum\"]")
    private WebElement placeholderSumHI;

    @FindBy(xpath = "//*[@id=\"internet-email\"]")
    private WebElement placeholderEmailHI;

    //Рассрочка

    @FindBy(xpath = "//*[@id=\"score-instalment\"]")
    private WebElement placeholderAccountI;

    @FindBy(xpath = "//*[@id=\"instalment-sum\"]")
    private WebElement placeholderSumI;

    @FindBy(xpath = "//*[@id=\"instalment-email\"]")
    private WebElement placeholderEmailI;

    //Задолженность

    @FindBy(xpath = "//*[@id=\"score-arrears\"]")
    private WebElement placeholderAccountD;

    @FindBy(xpath = "//*[@id=\"arrears-sum\"]")
    private WebElement placeholderSumD;

    @FindBy(xpath = "//*[@id=\"arrears-email\"]")
    private WebElement placeholderEmailD;


    //Услуги связи

    public String getPlaceholderNumberCS() {
        return placeholderNumberCS.getAttribute("placeholder");
    }

    public String getPlaceholderSumCS() {
        return placeholderSumCS.getAttribute("placeholder");
    }

    public String getPlaceholderEmailCS() {
        return placeholderEmailCS.getAttribute("placeholder");
    }

    //Домашний интернет

    public String getPlaceholderNumberHI() {
        return placeholderNumberHI.getAttribute("placeholder");
    }

    public String getPlaceholderSumHI() {
        return placeholderSumHI.getAttribute("placeholder");
    }

    public String getPlaceholderEmailHI() {
        return placeholderEmailHI.getAttribute("placeholder");
    }

    //Рассрочка

    public String getPlaceholderAccountI() {
        return placeholderAccountI.getAttribute("placeholder");
    }

    public String getPlaceholderSumI() {
        return placeholderSumI.getAttribute("placeholder");
    }

    public String getPlaceholderEmailI() {
        return placeholderEmailI.getAttribute("placeholder");
    }

    //Задолженность

    public String getPlaceholderAccountD() {
        return placeholderAccountD.getAttribute("placeholder");
    }

    public String getPlaceholderSumD() {
        return placeholderSumD.getAttribute("placeholder");
    }

    public String getPlaceholderEmailD() {
        return placeholderEmailD.getAttribute("placeholder");
    }


    public BasePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}
