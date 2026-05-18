package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

/**
 * LoginTest contains the actual test scenarios.
 * It extends BaseTest, so it inherits the setup (browser launch) and teardown (browser close) methods.
 */
public class LoginTest extends BaseTest {

    /**
     * @DataProvider is a powerful TestNG feature for Data-Driven Testing.
     * Instead of writing 15 separate @Test methods for 15 scenarios, we write ONE @Test method
     * and feed it different data.
     * 
     * The DataProvider returns a 2D Object array: Object[][]
     * Each row represents a single test execution.
     * Each column represents an argument passed to the test method.
     */
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
            // Username,        Password,           Expected Result/Message,        Scenario Description
            {"validUser",       "validPass123!",    "Success",                      "Valid login credentials"},
            {"invalidUser",     "wrongPass",        "Invalid username or password", "Invalid credentials"},
            {"lockedUser",      "validPass123!",    "Account is locked out",        "Locked-out user account"},
            {"",                "validPass123!",    "Username is required",         "Empty username field"},
            {"validUser",       "",                 "Password is required",         "Empty password field"},
            {"",                "",                 "Fields cannot be empty",       "Both fields empty"}
            // ... Add your remaining 10+ manual test case scenarios here
        };
    }

    /**
     * The @Test method maps its parameters to the columns provided by the @DataProvider.
     * It will execute once for EVERY row in the data provider.
     */
    @Test(dataProvider = "loginData")
    public void testLoginScenarios(String username, String password, String expectedResult, String scenarioDescription) {
        System.out.println("Executing Scenario: " + scenarioDescription);

        // 1. Initialize the Page Object
        LoginPage loginPage = new LoginPage(driver);

        // 2. Perform the action
        loginPage.login(username, password);

        // 3. Verify the result using Assertions
        if (expectedResult.equals("Success")) {
            // Example: Verify we navigated to the dashboard after a successful login
            // Using explicit wait concept here to ensure the URL changed before asserting
            // wait.until(ExpectedConditions.urlContains("/dashboard"));
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("dashboard"), 
                "Login failed for valid credentials. User not redirected to dashboard.");
        } else {
            // For failure scenarios, verify the correct error message is displayed
            String actualErrorMessage = loginPage.getErrorMessage();
            Assert.assertEquals(actualErrorMessage, expectedResult, 
                "Error message mismatch for scenario: " + scenarioDescription);
        }
    }
}
