package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * BaseTest acts as the foundation for all test classes.
 * It handles the setup and teardown of the WebDriver instance.
 */
public class BaseTest {

    // Protected WebDriver so it can be accessed by test classes inheriting BaseTest
    protected WebDriver driver;

    /**
     * @BeforeMethod runs before EVERY test method (@Test) in TestNG.
     * This ensures each test starts with a fresh, clean browser session,
     * preventing tests from interfering with each other (Test Isolation).
     */
    @BeforeMethod
    public void setUp() {
        // Selenium 4 standard: WebDriverManager is no longer needed!
        // Selenium Manager is built into Selenium 4.6.0+, which automatically downloads
        // the correct browser driver (e.g., chromedriver) for your browser version.
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized"); // Start the browser maximized
        options.addArguments("--remote-allow-origins=*"); // Fix for some Chrome version websocket issues
        
        // Initialize the ChromeDriver
        driver = new ChromeDriver(options);
        
        // Set an Implicit Wait as a fallback (Wait up to 10 seconds for elements to appear in the DOM)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // Navigate to the Project Antigravity Application (Replace with your actual URL)
        driver.get("http://localhost:3000/login"); 
    }

    /**
     * @AfterMethod runs after EVERY test method (@Test) in TestNG,
     * regardless of whether the test passed or failed.
     * This is crucial for cleaning up resources and preventing memory leaks.
     */
    @AfterMethod
    public void tearDown() {
        // Quit the driver and close all associated windows
        if (driver != null) {
            driver.quit(); 
        }
    }
}
