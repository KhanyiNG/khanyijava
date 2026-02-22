import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class loginFirstAttempt {


    //Parent (Web Driver) - allows communication with the broswer.
    //Child (Driver) - starts the broswer.
    WebDriver driver;


    //Mark the method as a test method.
    @Test
    public void login() {

        //All the broswers are supported. The statement starts the broswer.
        driver = new ChromeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();
        driver.findElement(By.id("login-email")).sendKeys("ngomakhanyi88@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("Khanyisile@21");
        driver.findElement(By.id("login-submit")).click();

        driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).isDisplayed();

        String myCoursesText = driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).getText();
        System.out.println(myCoursesText);
        Assert.assertEquals(myCoursesText,"Welcome back, Khanyisile! \uD83D\uDC4B");
    }

//Testing if the git is working fine.


}
