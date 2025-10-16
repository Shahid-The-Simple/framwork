package com.box.versions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class versions {
    public static void main(String[] args) throws InterruptedException {

        // Set path to ChromeDriver
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\Shahid\\Downloads\\chromedriver-win64 (2)\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();

        // Step 1: Go to Box login page
        driver.get("https://app.box.com/login");

        // Step 2: Login
        driver.findElement(By.id("login-email")).sendKeys("erik@filefuze.co");
        driver.findElement(By.id("login-submit")).click();
        driver.findElement(By.id("password-login")).sendKeys("CloudFuze@2024" + Keys.ENTER);
        Thread.sleep(8000);

        // Step 3: Search or directly open target folder
        driver.get("https://filefuze1.app.box.com/folder/334689373411");
        Thread.sleep(5000);

        // Step 4: Click "New" or "Upload" menu -- multiple versions of Box Test_20mb 1.txt
        for(int i=0; i<50; i++) {
        driver.findElement(By.xpath("//*[@data-testid='new-item-menu-button']")).click();
        Thread.sleep(2000);

        // Step 5: Click "File Upload"
        driver.findElement(By.xpath("//li[@data-target-id='MenuItem-uploadNewFile']")).click();
        Thread.sleep(3000);

        // Step 6: Find the hidden input[type='file'] and send local file path
        WebElement uploadInput = driver.findElement(By.xpath("//input[@type='file']"));
        uploadInput.sendKeys("C:\\Users\\Shahid\\Downloads\\Test_20mb 1.txt");

        // Step 7: Wait for upload to complete
        Thread.sleep(10000);
        

        System.out.println("✅ File uploaded successfully to Box!");
        
        }

        driver.quit();
    }
}
