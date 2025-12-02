package demo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class hello {

    WebDriver driver;

        @BeforeEach
        public void setup() {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            System.out.println("setup");
        }

        @Test
        public void openGoogleTest() {
            driver.get("https://www.google.com");
            System.out.println("Title is: " + driver.getTitle());
        }
        @Test
        public void openGoogleTest1() {
        driver.get("https://www.google.com");
        System.out.println("Title1 is: " + driver.getTitle());
         }

        @AfterEach
        public void tearDown() {
            if (driver != null) {
                driver.quit();
                System.out.println("tearDown");
            }
        }
    }


