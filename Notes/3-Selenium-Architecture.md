# Day 03 – Selenium WebDriver Architecture

Today we are going to understand **how Selenium works internally**.

Don't worry about difficult technical words. I'll explain everything with a simple real-life example.

This is an important interview topic because interviewers frequently ask:

- Explain Selenium architecture.
- How does Selenium communicate with the browser?
- What is ChromeDriver?
- What is WebDriver?
- What is the role of a browser driver?

---

# 1. First, understand the basic concept

Imagine you want to open Google using Selenium.

You write a Java program:

```java
WebDriver driver = new ChromeDriver();

driver.get("https://www.google.com");
```

You might wonder:

**How does Java communicate with Google Chrome?**

Java cannot directly control Chrome just because we wrote this code.

There is a communication process between Java, Selenium and the browser.

Let's understand that process.

# 2. Selenium Architecture – Simple Explanation

Think about ordering food in a restaurant.

There are three important people:

1. Customer
2. Waiter
3. Kitchen staff

How does it work?

- Customer gives an order to the waiter.
- Waiter communicates the order to the kitchen.
- Kitchen prepares the food.
- Waiter brings the food to the customer.

Similarly, Selenium works through communication between different components.

| Restaurant example | Selenium example |
|---|---|
| Customer | Java program |
| Waiter | Selenium WebDriver |
| Communication with kitchen | Browser driver |
| Kitchen | Browser |

For example:

You write a command in Java:

```java
driver.get("https://www.google.com");
```

The communication happens through Selenium WebDriver and the browser driver, which sends the appropriate command to Chrome.

Chrome opens Google and performs the requested action.

**Remember:** ChromeDriver acts as a bridge between Selenium WebDriver and Google Chrome.

---

# 3. Important components of Selenium Architecture

There are five important components to understand.

### 1. Programming Language

We write automation scripts using a programming language.

Examples:
- Java
- Python
- JavaScript
- C#

We are using Java.

Example:

```java
driver.get("https://www.google.com");
```

This is a Java Selenium command.

### 2. Selenium Client Library (Language Binding)

What is a client library?

Simply, it is a collection of classes and methods that allows us to write Selenium commands using our programming language.

For example, when using Java, we import Selenium classes:

```java
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
```

These classes are provided by the Selenium Java library.

**Easy way to remember:**

Java is the language.

Selenium Java Client Library provides the Selenium classes and methods that Java programs use.

### 3. Browser Driver

This is a very important concept.

Different browsers require their respective drivers.

| Browser | Driver |
|---|---|
| Google Chrome | ChromeDriver |
| Mozilla Firefox | GeckoDriver |
| Microsoft Edge | EdgeDriver |
| Safari | SafariDriver |

Why do we need these drivers?

Because each browser has its own way of receiving and executing automation commands.

The browser driver helps Selenium communicate with the corresponding browser.

**Real-time example:**

Suppose you want to automate Chrome.

Your Java program sends a command through Selenium WebDriver.

ChromeDriver receives the command and communicates with Chrome.

Chrome performs the action.

### 4. Browser

The browser is where the actual actions happen.

Examples:
- Chrome
- Firefox
- Edge
- Safari

When Selenium sends the command to open Google, the browser actually opens the website.

### 5. Communication Protocol

Now let's understand one important technical term.

**What is a protocol?**

A protocol is a set of rules that allows two systems to communicate with each other.

For example, when you communicate with someone, both people need to understand the language being used.

Similarly, Selenium and browser drivers need common communication rules.

Modern Selenium WebDriver uses the **W3C WebDriver Protocol**.

Your PDF mentions JSON Wire Protocol.

Important difference:

- Selenium 3 commonly used the JSON Wire Protocol.
- Selenium 4 uses the W3C WebDriver Protocol as its standard.

For interviews, remember that W3C WebDriver Protocol is used in modern Selenium.

---

# 4. Understand the complete flow with an example

Suppose you write:

```java
driver.get("https://www.google.com");
```

What happens internally?

Let's understand step by step.

**Step 1: Java program**

You write the Selenium command in Java.

**Step 2: Selenium Client Library**

The Selenium Java library processes your WebDriver command.

**Step 3: Browser Driver**

ChromeDriver receives the browser automation request.

**Step 4: Communication Protocol**

The command is communicated using the W3C WebDriver Protocol.

**Step 5: Browser**

Chrome receives the command and opens Google.

**Step 6: Response**

The browser driver returns the result to Selenium, which makes the result available to your Java program.

### Remember this flow:

```text
Java Program
     |
     v
Selenium Client Library
     |
     v
ChromeDriver
     |
     v
W3C WebDriver Protocol
     |
     v
Google Chrome
     |
     v
Website Opens
```

This is the basic Selenium WebDriver communication flow.

---

# 5. What is WebDriver?

Your PDF introduces the WebDriver interface in the architecture section.

Let's understand it.

WebDriver is an interface provided by Selenium.

It defines methods that allow us to control a browser.

Some important methods are:

| Method | Purpose |
|---|---|
| get() | Opens a website |
| getTitle() | Gets the page title |
| getCurrentUrl() | Gets the current URL |
| close() | Closes the current browser window |
| quit() | Closes the entire browser session |
| findElement() | Finds a web element |
| navigate() | Performs browser navigation |
| manage() | Manages browser settings |

Example:

```java
WebDriver driver = new ChromeDriver();

driver.get("https://www.google.com");

System.out.println(driver.getTitle());

driver.quit();
```

Don't worry if you don't understand all these methods yet. We'll study them separately.

---

# 6. Difference between WebDriver and ChromeDriver

This is a frequently asked interview question.

| WebDriver | ChromeDriver |
|---|---|
| It is an interface. | It is a class. |
| It defines browser automation methods. | It provides Chrome-specific browser automation. |
| It is provided by Selenium. | It is used to control Chrome. |
| It is not specific to one browser. | It is specific to Chrome. |

Example:

```java
WebDriver driver = new ChromeDriver();
```

Understand this carefully:

- `WebDriver` is the interface.
- `driver` is the reference variable.
- `new ChromeDriver()` creates a ChromeDriver object.

We will study Java interfaces and implementation in more detail when necessary.

---

# 7. What happens when we execute ChromeDriver?

Your PDF contains this old-style code:

```java
System.setProperty(
    "webdriver.chrome.driver",
    "./driver/chromedriver.exe"
);

ChromeDriver driver = new ChromeDriver();
```

Let's understand it.

**System.setProperty()**

In older Selenium setups, we manually specified the location of ChromeDriver.

**ChromeDriver driver = new ChromeDriver();**

This creates a new Chrome browser automation session.

**Important modern update:**

With Selenium 4.6 and later, Selenium Manager can automatically discover, download and manage compatible browser drivers in supported setups.

Therefore, manual `System.setProperty()` configuration is generally not necessary for a standard modern setup.

We'll practise the modern installation approach in our setup module.

---

# 8. Important interview questions

### Q1. Explain Selenium WebDriver architecture.

**Answer:**

Selenium WebDriver architecture consists of a programming language, Selenium client library, browser driver and browser.

We write automation scripts using Java. The Selenium client library processes our commands and communicates with the browser driver using the W3C WebDriver Protocol. The browser driver sends the commands to the browser, which performs the requested actions and returns the response.

### Q2. Why do we need ChromeDriver?

ChromeDriver acts as a communication bridge between Selenium WebDriver and Google Chrome. It receives automation commands and helps execute them in Chrome.

### Q3. Which protocol does Selenium 4 use?

Selenium 4 uses the W3C WebDriver Protocol.

### Q4. What is the difference between JSON Wire Protocol and W3C WebDriver Protocol?

JSON Wire Protocol was used in older Selenium versions, particularly Selenium 3.

W3C WebDriver Protocol is the standard protocol used in Selenium 4.

### Q5. Can Selenium directly communicate with a browser?

Selenium WebDriver uses browser-specific drivers to communicate with browsers.

### Q6. What is a Selenium Client Library?

It provides programming-language-specific classes and methods that allow developers to write Selenium automation scripts.

---
