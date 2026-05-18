package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * LoginPage follows the Page Object Model (POM) design pattern.
 * This class encapsulates all the WebElements and actions (methods) related to the Login Page.
 * By keeping UI elements and test logic separate, our framework becomes much more maintainable!
 */
public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    /**
     * @FindBy Annotations replace the traditional driver.findElement(By...) approach.
     * It makes the code cleaner and easier to read.
     * Note: Adjusted the locators to match your actual frontend `Login.js` structure!
     */
    @FindBy(css = "input[placeholder='yourname']") 
    private WebElement usernameInput;

    @FindBy(css = "input[type='password']") 
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']") 
    private WebElement loginButton;

    // We'll use a generic XPath to find any Toast error message since you use 'sonner' for toasts
    @FindBy(xpath = "//li[contains(@data-type, 'error')]") 
    private WebElement errorMessage;

    /**
     * Constructor for the LoginPage
     * @param driver The WebDriver instance passed from the Test class
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        
        // Initialize explicit wait (Wait up to 10 seconds for specific conditions)
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        /*
         * WHY IS PageFactory.initElements NECESSARY?
         * When we use @FindBy annotations, those elements are just declared, not found yet.
         * PageFactory.initElements() tells Selenium to go and initialize (find) all the elements
         * marked with @FindBy on this page using the provided WebDriver.
         * If you forget this line, you will get a NullPointerException when trying to use the elements!
         */
        PageFactory.initElements(driver, this);
    }

    /**
     * Performs the login action by filling in the credentials and clicking submit.
     */
    public void login(String username, String password) {
        /*
         * WHY EXPLICIT WAITS (WebDriverWait) INSTEAD OF Thread.sleep()?
         * 
         * Thread.sleep(5000) forces the script to pause for EXACTLY 5 seconds, even if the
         * element appears in 1 second. This wastes time and makes test suites run very slowly.
         * 
         * Explicit waits (like below) check for a condition (e.g., visibility). If the element
         * becomes visible in 1 second, it proceeds immediately. If it takes 9 seconds, it waits 9.
         * It only fails if it hits the maximum timeout (10s). This makes tests FAST and RELIABLE.
         */
        wait.until(ExpectedConditions.visibilityOf(usernameInput)).sendKeys(username);
        
        wait.until(ExpectedConditions.visibilityOf(passwordInput)).sendKeys(password);
        
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    /**
     * Gets the error message text displayed after a failed login.
     * @return The text of the error message.
     */
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
    }
}
