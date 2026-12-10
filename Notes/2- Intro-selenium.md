# Day 02 – Introduction to Selenium

Today we'll learn what Selenium is, why companies use it, its components, supported browsers, programming languages and applications.

This topic is important because interviewers commonly start Selenium interviews with these fundamental questions.

## 1. What is Selenium?

Your PDF defines Selenium as:

Selenium is a free and open-source web application automation tool used for functional testing of web applications.

Let's understand each word.

- **Free:** You don't need to pay a licence fee to use Selenium.
- **Open-source:** Its source code is publicly available.
- **Web application:** Applications accessed through a web browser.
- **Automation tool:** It helps execute browser actions automatically.
- **Functional testing:** Verifying whether application features work according to requirements.

### Real-time example

Imagine you are working as a QA engineer at an e-commerce company.

Your manager asks you to test the login functionality.

You need to verify:

1. Login with valid credentials.
2. Login with invalid credentials.
3. Login with empty fields.
4. Verify error messages.
5. Verify successful navigation after login.

You can use Selenium with Java to automate these operations.

Instead of manually performing these actions every time, Selenium executes them through your Java scripts.

**Interview answer:**

Selenium is a free, open-source automation tool primarily used for automating web applications. It supports multiple programming languages and browsers and is commonly used for functional and regression testing.

---

## 2. What are the components of Selenium?

Your PDF discusses different Selenium flavours.

Let's understand them individually.



### A. Selenium IDE

IDE stands for Integrated Development Environment.

Selenium IDE is a browser extension that allows testers to record and play back browser interactions.

**Example:**

Suppose you want to test a login page.

You start recording and perform:

1. Open the website.
2. Enter username.
3. Enter password.
4. Click Login.

Selenium IDE records these actions.

You can replay the recorded test.

**Remember:** Selenium IDE is useful for beginners and quick record-and-playback testing.

### B. Selenium RC (Remote Control)

Selenium RC was an older Selenium automation component.

It allowed testers to automate browsers using programming languages.

However, it required a server to communicate with browsers.

**Important:** Selenium RC is deprecated and replaced by Selenium WebDriver.

You should know it for interviews, but you don't need to practise it.

### C. Selenium WebDriver

This is the most important component for our learning.

Selenium WebDriver allows us to automate web browsers using programming languages such as Java and Python.

For example:

```java
WebDriver driver = new ChromeDriver();

driver.get("https://www.google.com");
```

What happens?

1. Selenium creates a Chrome browser session.
2. Chrome opens.
3. Google website loads.

We'll learn the complete architecture in our next lesson.

### D. Selenium Grid

Selenium Grid allows us to execute automation tests across multiple machines, browsers and operating system environments.

**Real-time example:**

Suppose your company wants to test its application in:

- Chrome on Windows.
- Firefox on Windows.
- Edge on Windows.
- Chrome on Linux.

Instead of executing everything sequentially on one machine, Selenium Grid can distribute tests across multiple machines.

This helps with parallel execution.

### Interview question

**Q. What are the components of Selenium?**

Answer:

The commonly discussed Selenium components are:

1. Selenium IDE
2. Selenium RC
3. Selenium WebDriver
4. Selenium Grid

Selenium RC is deprecated. WebDriver and Grid are particularly important in modern Selenium automation.

---

## 3. Which browsers does Selenium support?

According to your PDF, Selenium supports browsers such as:

1. Google Chrome
2. Mozilla Firefox
3. Microsoft Edge
4. Safari
5. Opera

For example, if your company develops a website, you may need to verify whether it works properly in Chrome and Firefox.

This is called **Cross-Browser Testing**.

### What is Cross-Browser Testing?

Cross-browser testing means testing a web application across different browsers to verify that it works consistently.

**Real-time example:**

Your application works correctly in Chrome but the login button doesn't work in Firefox.

This is a browser compatibility issue.

As a QA engineer, you need to identify and report it.

**Interview answer:**

Cross-browser testing is the process of verifying that a web application works correctly across different browsers and browser versions.

---

## 4. Which programming languages does Selenium support?

Your PDF lists several languages.

Important ones include:

- Java
- Python
- JavaScript
- C#
- Ruby

We are going to use **Java with Selenium WebDriver**.

### Why Java?

1. Java is widely used in enterprise applications.
2. It supports object-oriented programming.
3. It integrates with TestNG and Maven.
4. It is commonly used to build Selenium automation frameworks.

### Interview question

**Q. Can we use Python with Selenium?**

Yes. Selenium supports multiple programming languages, including Java, Python, JavaScript and C#.

---

## 5. What types of applications can Selenium automate?

This is an important interview question.

Selenium WebDriver is designed primarily for web application automation.

Examples:

| Application | Selenium WebDriver |
|---|---|
| Amazon website | Yes |
| Flipkart website | Yes |
| Banking website | Yes |
| Gmail website | Yes |
| Native Android application | No |
| Native Windows desktop application | No |

### What if we want to automate mobile applications?

We can use other tools.

| Tool | Purpose |
|---|---|
| Appium | Mobile application automation |
| Selenium | Web application automation |
| WinAppDriver | Windows desktop application automation (legacy technology) |

Your PDF also mentions Selendroid and Winium. These are older technologies; focus on understanding Appium for mobile automation.

---

## 6. Can Selenium perform performance testing?

No. Selenium is primarily a browser automation tool, not a performance testing tool.

### Understand with an example.

Suppose your website has 10,000 users.

You want to check:
- How quickly the server responds.
- How much load the server handles.
- Whether the application crashes under heavy traffic.

These are performance testing scenarios.

Tools commonly used include:

- Apache JMeter
- LoadRunner
- Gatling

Selenium can be integrated into some performance testing workflows, but it is not a replacement for dedicated load-testing tools.

**Interview answer:**

Selenium is not designed for performance testing. We generally use tools such as JMeter or LoadRunner to measure application performance under different loads.

---

## 7. Can we automate negative test cases using Selenium?

Yes!

This is specifically mentioned in your PDF.

### What is negative testing?

Negative testing means providing invalid, unexpected or incorrect inputs to verify whether the application handles them properly.

Example: Login page.

| Test scenario | Expected result |
|---|---|
| Valid username and password | Login successful |
| Invalid username | Error message |
| Invalid password | Error message |
| Empty username | Validation message |
| Empty password | Validation message |

Selenium can automate all these scenarios.

**Interview question:**

Can Selenium automate positive and negative test cases?

Yes. Selenium can automate both positive and negative functional test scenarios.

---

## 8. Which test cases should we automate first?

Your PDF mentions smoke testing.

Let's understand why.

Imagine developers release a new version of an application.

Before performing detailed testing, the QA team needs to verify whether the important functionalities are working.

For example:

1. Can the application open?
2. Can users log in?
3. Can users navigate to the home page?
4. Can users access important modules?

These are examples of smoke testing scenarios.

If basic functionality fails, there is little value in continuing extensive testing.

Therefore, important smoke test cases are often automated early.

Other good automation candidates include:
- Frequently executed test cases.
- Stable functionalities.
- Repetitive regression test cases.
- Data-driven scenarios.

Not every test case should be automated.

---

# 9. Important interview questions

Prepare these questions.

| No. | Interview question |
|---|---|
| 1 | What is Selenium? |
| 2 | Is Selenium free or paid? |
| 3 | What are the components of Selenium? |
| 4 | What is Selenium WebDriver? |
| 5 | What is Selenium IDE? |
| 6 | What is Selenium Grid? |
| 7 | What is Selenium RC? |
| 8 | Which browsers does Selenium support? |
| 9 | Which programming languages does Selenium support? |
| 10 | Can Selenium automate mobile applications? |
| 11 | Can Selenium perform performance testing? |
| 12 | Can Selenium automate negative test cases? |
| 13 | What is cross-browser testing? |
| 14 | Which test cases should be automated first? |
| 15 | Is 100% automation possible? |



