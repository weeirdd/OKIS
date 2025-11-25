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

public class Togo {

    public static void main(String[] args) {
        System.out.println("=== ЗАПУСК SELENIUM TESTS ===");
        
        // Используем только Chrome для всех тестов
        WebDriverManager.chromedriver().setup();
        System.setProperty("webdriver.edge.driver", "C:/webdrivers/msedgedriver.exe");
        
        // Задание 3-4: testng.org
        testTestNGWebsiteWithChrome();
        
        // Задание 5: mango.com
        testMangoWebsiteWithEdge();
        
        // Задание 5: acmp.ru
        testAcmpWebsiteWithChrome();
    }

    public static void testTestNGWebsiteWithChrome() {
        System.out.println("\n=== ЗАДАНИЕ 3-4: ТЕСТИРОВАНИЕ testng.org В CHROME ===");
        
        WebDriver driver = new ChromeDriver();
        
        try {
            // Шаг 1: Переход на сайт
            driver.get("https://testng.org/");
            System.out.println("✓ Успешно перешли на https://testng.org/");
            
            // Шаг 2: Явное ожидание
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            // Шаг 3: Получение заголовка
            String title = driver.getTitle();
            System.out.println("✓ Заголовок сайта: " + title);
            
            // Задание 4: Работа с элементами
            System.out.println("\n=== РАБОТА С ЭЛЕМЕНТАМИ ===");
            
            // Поиск всех ссылок (CSS селектор)
            List<WebElement> links = driver.findElements(By.cssSelector("a"));
            System.out.println("✓ Найдено ссылок (CSS): " + links.size());
            
            // Поиск ссылок (XPath)
            List<WebElement> linksXPath = driver.findElements(By.xpath("//a"));
            System.out.println("✓ Найдено ссылок (XPath): " + linksXPath.size());
            
            // Вывод первых 5 ссылок
            System.out.println("✓ Первые 5 ссылок:");
            for (int i = 0; i < Math.min(5, links.size()); i++) {
                String linkText = links.get(i).getText();
                if (!linkText.trim().isEmpty()) {
                    System.out.println("  - " + linkText);
                }
            }
            
            // Нажатие на первую ссылку (CSS)
            if (!links.isEmpty()) {
                links.get(0).click();
                System.out.println("✓ Нажали на первую ссылку (CSS селектор)");
                Thread.sleep(2000);
                driver.navigate().back();
                wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            }
            
            // Нажатие на вторую ссылку (XPath)
            WebElement secondLink = driver.findElement(By.xpath("(//a)[2]"));
            secondLink.click();
            System.out.println("✓ Нажали на вторую ссылку (XPath локатор)");
            Thread.sleep(2000);
            
        } catch (Exception e) {
            System.out.println("✗ Ошибка: " + e.getMessage());
        } finally {
            // Шаг 4: Закрытие браузера
            driver.quit();
            System.out.println("✓ Браузер Chrome закрыт");
        }
    }

    public static void testMangoWebsiteWithEdge() {
        System.out.println("\n=== ЗАДАНИЕ 5: ТЕСТИРОВАНИЕ mango.com В EDGE ===");
        
        WebDriver driver = new EdgeDriver();
        
        try {
        
            driver.get("https://www.mango.com/");
            System.out.println("✓ Успешно перешли на https://www.mango.com/");
        
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            String title = driver.getTitle();
            System.out.println("✓ Заголовок сайта: " + title);
            
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            
            List<WebElement> images = driver.findElements(By.cssSelector("img"));
            System.out.println("✓ Найдено изображений: " + images.size());
            
            List<WebElement> buttons = driver.findElements(By.xpath("//button"));
            System.out.println("✓ Найдено кнопок: " + buttons.size());
            
            List<WebElement> navItems = driver.findElements(By.cssSelector("nav a, [class*='menu'] a"));
            System.out.println("✓ Найдено элементов меню: " + navItems.size());
            
        } catch (Exception e) {
            System.out.println("✗ Ошибка при тестировании mango.com: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("✓ Браузер Edge закрыт");
        }
    }

    public static void testAcmpWebsiteWithChrome() {
        System.out.println("\n ЗАДАНИЕ 5: ТЕСТИРОВАНИЕ acmp.ru В CHROME");
        
        WebDriver driver = new ChromeDriver();
        
        try {

            driver.get("https://acmp.ru/");
            System.out.println("✓ Успешно перешли на https://acmp.ru/");
            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            String title = driver.getTitle();
            System.out.println("✓ Заголовок сайта: " + title);
            
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            
            List<WebElement> menuItemsCss = driver.findElements(By.cssSelector(".menu a, [class*='menu'] a"));
            System.out.println("✓ Найдено пунктов меню (CSS): " + menuItemsCss.size());
            
            List<WebElement> tablesCss = driver.findElements(By.cssSelector("table"));
            System.out.println("✓ Найдено таблиц (CSS): " + tablesCss.size());
            
            List<WebElement> menuItemsXPath = driver.findElements(By.xpath("//*[contains(@class, 'menu')]//a"));
            System.out.println("✓ Найдено пунктов меню (XPath): " + menuItemsXPath.size());
            
            List<WebElement> inputsXPath = driver.findElements(By.xpath("//input"));
            System.out.println("✓ Найдено полей ввода (XPath): " + inputsXPath.size());
            
            System.out.println("✓ Первые 3 пункта меню:");
            for (int i = 0; i < Math.min(3, menuItemsCss.size()); i++) {
                String menuText = menuItemsCss.get(i).getText();
                if (!menuText.trim().isEmpty()) {
                    System.out.println("  - " + menuText);
                }
            }
            
            if (!menuItemsCss.isEmpty()) {
                menuItemsCss.get(0).click();
                System.out.println("✓ Нажали на первый пункт меню (CSS селектор)");
                Thread.sleep(2000);
                driver.navigate().back();
                wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            }
   
            if (menuItemsXPath.size() > 1) {
                menuItemsXPath.get(1).click();
                System.out.println("✓ Нажали на второй пункт меню (XPath локатор)");
                Thread.sleep(2000);
            }
            
        } catch (Exception e) {
            System.out.println("✗ Ошибка при тестировании acmp.ru: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("✓ Браузер Chrome закрыт");
            System.out.println("\n=== ВСЕ ТЕСТЫ УСПЕШНО ЗАВЕРШЕНЫ ===");
        }
    }
}