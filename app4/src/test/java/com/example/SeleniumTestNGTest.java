package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

public class SeleniumTestNGTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testTestNGWebsiteTitle() {
        driver.get("https://testng.org/");
        
        String title = driver.getTitle();
        System.out.println("Заголовок TestNG: " + title);
        
        assert title.contains("TestNG") : "Заголовок не содержит 'TestNG'";
    }

    @Test
    public void testTableOfContentsElements() {
        driver.get("https://testng.org/");
        
        // Ожидание и поиск элементов содержания
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector(".toc > ul > li")
        ));
        
        List<WebElement> tocItems = driver.findElements(
            By.cssSelector(".toc > ul > li > a")
        );
        
        assert !tocItems.isEmpty() : "Элементы содержания не найдены";
        System.out.println("Найдено элементов: " + tocItems.size());
    }

    @Test
    public void testMangoWebsite() {
        WebDriverManager.edgedriver().setup();
        driver = new EdgeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        driver.get("https://www.mango.com/");
        
        String title = driver.getTitle();
        System.out.println("Заголовок Mango: " + title);
        
        assert title.contains("Mango") : "Заголовок не содержит 'Mango'";
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}