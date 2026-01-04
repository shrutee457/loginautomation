import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class SignUpAutomation {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://authorized-partner.vercel.app/register?step=setup");
        WebElement firstname = driver.findElement(By.cssSelector("input[name='firstName']"));
        firstname.sendKeys("Shruti");
        WebElement lastname = driver.findElement(By.cssSelector("input[name='lastName']"));
        lastname.sendKeys("Gupta");
        WebElement email = driver.findElement(By.cssSelector("input[type='email']"));
        email.sendKeys("shruti123@gmail.com");
        WebElement phonenumber = driver.findElement(By.cssSelector("input[name='phoneNumber']"));
        phonenumber.sendKeys("9824140703");
  WebElement password = driver.findElement(By.name("password"));
 password.sendKeys("Shrutee@cmd2428");
        WebElement confirmpassword = driver.findElement(By.xpath("//input[@name='confirmPassword']"));
        confirmpassword.sendKeys("Shrutee@2428");
        WebElement nextbutton = driver.findElement(By.xpath("//button[text()='Next']"));
        nextbutton.click();

    }

}
