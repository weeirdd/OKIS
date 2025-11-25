package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

public class SeleniumTest {

    public static void main(String[] args) {
        // Задание 3: Работа с testng.org в Chrome
        testTestNGWebsiteWithChrome();
        
        // Задание 5: Работа с mango.com в Edge
        testMangoWebsiteWithEdge();
        
        // Задание 5: Работа с calendar.google.com в Chrome
        testGoogleCalendarWithChrome();
    }

    // Задание 3: Функционал для testng.org в Chrome
    public static void testTestNGWebsiteWithChrome() {
        System.out.println("=== ЗАДАНИЕ 3: ТЕСТИРОВАНИЕ testng.org В CHROME ===");
        
        // Шаг 1: Конфигурация браузера и переход на сайт
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        
        try {
            // Шаг 1: Переход на главную страницу
            driver.get("https://testng.org/");
            System.out.println("✓ Успешно перешли на https://testng.org/");
            
            // Шаг 2: Явное ожидание
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            // Шаг 3: Получение заголовка сайта
            String title = driver.getTitle();
            System.out.println("✓ Заголовок сайта: " + title);
            
            // Задание 4: Работа с элементами
            testTableOfContents(driver, wait);
            
        } finally {
            // Шаг 4: Закрытие браузера
            driver.quit();
            System.out.println("✓ Браузер Chrome закрыт");
        }
    }

    // Задание 4: Работа с элементами Table of Contents
    public static void testTableOfContents(WebDriver driver, WebDriverWait wait) {
        System.out.println("\n=== ЗАДАНИЕ 4: РАБОТА С TABLE OF CONTENTS ===");
        
        try {
            // Ожидание загрузки элементов содержания
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".toc > ul > li")
            ));
            
            // Поиск всех элементов содержания методом CSS селектора
            List<WebElement> tocItems = driver.findElements(
                By.cssSelector(".toc > ul > li > a")
            );
            
            // Вывод списка подпунктов в консоль
            System.out.println("✓ Список подпунктов содержания:");
            for (WebElement item : tocItems) {
                System.out.println("  - " + item.getText());
            }
            
            // Нажатие на элемент методом CSS селектора
            if (!tocItems.isEmpty()) {
                WebElement firstItem = tocItems.get(0);
                firstItem.click();
                System.out.println("✓ Нажали на первый элемент содержания (CSS селектор)");
                
                // Небольшая задержка для демонстрации
                Thread.sleep(2000);
            }
            
            // Возврат на главную для демонстрации XPath
            driver.navigate().back();
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".toc > ul > li")
            ));
            
            // Нажатие на элемент методом XPath локатора
            WebElement secondItem = driver.findElement(
                By.xpath("//div[@class='toc']//ul/li[2]/a")
            );
            secondItem.click();
            System.out.println("✓ Нажали на второй элемент содержания (XPath локатор)");
            
        } catch (Exception e) {
            System.out.println("✗ Ошибка при работе с элементами: " + e.getMessage());
        }
    }

    // Задание 5: Тестирование mango.com в Edge
    public static void testMangoWebsiteWithEdge() {
        System.out.println("\n=== ЗАДАНИЕ 5: ТЕСТИРОВАНИЕ mango.com В EDGE ===");
        
        WebDriverManager.edgedriver().setup();
        WebDriver driver = new EdgeDriver();
        
        try {
            // Переход на сайт
            driver.get("https://www.mango.com/");
            System.out.println("✓ Успешно перешли на https://www.mango.com/");
            
            // Явное ожидание
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            // Получение заголовка
            String title = driver.getTitle();
            System.out.println("✓ Заголовок сайта: " + title);
            
            // Работа с элементами - поиск логотипа
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("[data-testid='header-logo']")
            ));
            
            WebElement logo = driver.findElement(By.cssSelector("[data-testid='header-logo']"));
            System.out.println("✓ Логотип найден: " + logo.isDisplayed());
            
            // Поиск элементов навигации методом XPath
            List<WebElement> navItems = driver.findElements(
                By.xpath("//nav//a[contains(@class, 'link')]")
            );
            System.out.println("✓ Найдено элементов навигации: " + navItems.size());
            
        } catch (Exception e) {
            System.out.println("✗ Ошибка при тестировании mango.com: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("✓ Браузер Edge закрыт");
        }
    }

    // Задание 5: Тестирование calendar.google.com в Chrome
    public static void testGoogleCalendarWithChrome() {
        System.out.println("\n=== ЗАДАНИЕ 5: ТЕСТИРОВАНИЕ calendar.google.com В CHROME ===");
        
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        
        try {
            // Переход на сайт
            driver.get("https://calendar.google.com/");
            System.out.println("✓ Успешно перешли на https://calendar.google.com/");
            
            // Явное ожидание
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            // Получение заголовка
            String title = driver.getTitle();
            System.out.println("✓ Заголовок сайта: " + title);
            
            // Работа с элементами - поиск кнопки входа
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("a[href*='accounts.google.com']")
            ));
            
            WebElement signInButton = driver.findElement(
                By.cssSelector("a[href*='accounts.google.com']")
            );
            System.out.println("✓ Кнопка входа найдена: " + signInButton.getText());
            
            // Поиск элементов методом XPath
            WebElement createButton = driver.findElement(
                By.xpath("//span[contains(text(),'Создать') or contains(text(),'Create')]")
            );
            System.out.println("✓ Кнопка создания найдена: " + createButton.getText());
            
        } catch (Exception e) {
            System.out.println("✗ Ошибка при тестировании calendar.google.com: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("✓ Браузер Chrome закрыт");
        }
    }
}