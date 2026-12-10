# **Day 04 – Selenium WebDriver Interface Hierarchy**

Today we will understand **how SearchContext, WebDriver, RemoteWebDriver and ChromeDriver are connected**.

This topic is important because interviewers often ask:

- What is SearchContext?
- What is WebDriver?
- What is RemoteWebDriver?
- What is the difference between WebDriver and ChromeDriver?
- Why do we write `WebDriver driver = new ChromeDriver()`?

Let's understand it step by step.

## **1. First, what is an interface?**

An **interface is like a set of rules or a contract**.

Imagine a TV remote. It has buttons such as:

- Power
- Volume up
- Volume down
- Channel change

The remote tells you what actions are available. The TV performs the actual work when you press a button.

Similarly, in Java:

- An interface declares methods.
- A class provides the implementation of those methods.

For example:

```
interface Animal {
    void sound();
}

class Dog implements Animal {
    public void sound() {
        System.out.println("Bark");
    }
}
```

Here:

- `Animal` is an interface.
- `sound()` is the method declared in it.
- `Dog` implements the interface and provides the actual code.

## **2. Selenium WebDriver hierarchy**

Your PDF explains the following hierarchy:

**SearchContext**

Interface

WebDriver extends SearchContext

**WebDriver**

Interface

RemoteWebDriver implements WebDriver

**RemoteWebDriver**

Class

Browser-specific classes extend RemoteWebDriver

**ChromeDriver**

Class

**FirefoxDriver**

Class

**EdgeDriver**

Class

Remember these three relationships:

1. `WebDriver` extends `SearchContext`.
2. `RemoteWebDriver` implements `WebDriver`.
3. `ChromeDriver` extends `RemoteWebDriver`.

## **3. Understand each component**

### **A. SearchContext**

`SearchContext` is the top-level interface in this hierarchy.

Its main responsibility is finding elements on a webpage.

It provides two methods:

| Method           | Purpose                          |
| ---------------- | -------------------------------- |
| `findElement()`  | Finds the first matching element |
| `findElements()` | Finds all matching elements      |

For example, imagine a login page with an email textbox.

Selenium needs to find that textbox before entering an email address.

That's where `findElement()` is used.

### **B. WebDriver**

`WebDriver` is an interface that extends `SearchContext`.

It provides methods to control the browser.

Important methods from your PDF:

| Method            | Purpose                                     |
| ----------------- | ------------------------------------------- |
| `get()`           | Opens a URL                                 |
| `getTitle()`      | Gets the page title                         |
| `getCurrentUrl()` | Gets the current URL                        |
| `close()`         | Closes the current browser window           |
| `quit()`          | Closes the entire browser session           |
| `navigate()`      | Performs browser navigation                 |
| `manage()`        | Manages browser settings                    |
| `switchTo()`      | Switches between windows, frames and alerts |

Don't try to memorize everything today. Just understand that WebDriver provides browser-control operations.

### **C. RemoteWebDriver**

`RemoteWebDriver` is a class that implements the WebDriver interface.

It also implements other Selenium interfaces, such as:

- `JavascriptExecutor`
- `TakesScreenshot`

For example:

- `JavascriptExecutor` allows JavaScript execution in the browser.
- `TakesScreenshot` provides screenshot functionality.

### **D. ChromeDriver**

`ChromeDriver` is a browser-specific class.

It extends `RemoteWebDriver` and allows Selenium to control Google Chrome.

Similarly:

- `FirefoxDriver` controls Firefox.
- `EdgeDriver` controls Microsoft Edge.

## **4. Understand this important Java statement**

```
WebDriver driver = new ChromeDriver();
```

Let's divide it:

- `WebDriver` – interface/reference type.
- `driver` – reference variable name.
- `new ChromeDriver()` – creates a ChromeDriver object.

**Why do we use WebDriver instead of ChromeDriver on the left side?**

Because WebDriver provides common browser-control methods. We can change the browser implementation without changing most of our automation code.

For example:

```
WebDriver driver = new ChromeDriver();
```

If we want Firefox:

```
WebDriver driver = new FirefoxDriver();
```

The reference type remains the same.

This is an example of **polymorphism** in Java. You will understand it better as we practise more Java code.

## **5. Small practical example**

```
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        System.out.println(driver.getTitle());

        System.out.println(driver.getCurrentUrl());

        driver.quit();
    }
}
```

What happens?

1. `new ChromeDriver()` launches Chrome.
2. `driver.get()` opens Google.
3. `getTitle()` retrieves the page title.
4. `getCurrentUrl()` retrieves the current URL.
5. `quit()` closes the browser session.

Modern Selenium note: Your PDF describes the hierarchy correctly at a high level. Some implementation details can vary by Selenium version, but this is the core relationship to understand.

## **6. Interview questions**

**Q1. What is SearchContext?**

SearchContext is the top-level Selenium interface that provides methods to locate web elements, such as `findElement()` and `findElements()`.

**Q2. What is WebDriver?**

WebDriver is an interface in Selenium that provides methods to control a web browser.

**Q3. What is RemoteWebDriver?**

RemoteWebDriver is a class that implements WebDriver and provides the underlying browser automation functionality.

**Q4. What is ChromeDriver?**

ChromeDriver is a browser-specific class used to automate Google Chrome.

**Q5. Why do we write&#x20;**`WebDriver driver = new ChromeDriver()`**?**

Because WebDriver provides common browser-control methods, and ChromeDriver provides the Chrome-specific implementation. This also supports polymorphism.

