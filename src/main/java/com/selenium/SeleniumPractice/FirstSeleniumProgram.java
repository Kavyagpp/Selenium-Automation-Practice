package com.selenium.SeleniumPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSeleniumProgram {

    public static void main(String[] args) {

        // Create Chrome browser object
        WebDriver driver = new ChromeDriver();

        // Open Google website
        driver.get("https://www.google.com");

        // Print website title
        System.out.println("Page Title: " + driver.getTitle());

        // Print current URL
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Close the browser
        //driver.quit();
    }
}

