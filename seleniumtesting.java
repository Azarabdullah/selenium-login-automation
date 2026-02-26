import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginAutomationTest {

    public static void main(String[] args) {

      
        WebDriver driver = new ChromeDriver();

        // Open login page
        driver.get("https://the-internet.herokuapp.com/login");

        driver.manage().window().maximize();

        // -------- VALID LOGIN 
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String successMessage = driver.findElement(By.id("flash")).getText();
        System.out.println("Valid Login Message: " + successMessage);

        // Logout
        driver.findElement(By.linkText("Logout")).click();

        // -------- INVALID LOGIN 
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("WrongPassword");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String errorMessage = driver.findElement(By.id("flash")).getText();
        System.out.println("Invalid Login Message: " + errorMessage);

        // Close browser
        driver.quit();
    }
}