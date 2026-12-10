Great! Let's learn one of the most important Selenium interview topics.

# **Day 07 – Difference between&#x20;**`close()`**&#x20;and&#x20;**`quit()`

Both commands are used to close browser windows, but they work differently.

## **1.&#x20;**`driver.close()`

**Meaning:** Closes only the currently focused browser window.

Imagine you have opened two Chrome tabs or windows using Selenium.

If you execute:

```
driver.close();
```

Only the current window will close. Other windows belonging to the same WebDriver session remain open.

**Real-life example:** You have opened Google and YouTube in separate browser windows. You want to close only YouTube while keeping Google open.

## **2.&#x20;**`driver.quit()`

**Meaning:** Closes all browser windows opened by that WebDriver session and ends the WebDriver session.

```
driver.quit();
```

**Real-life example:** You have finished testing an entire website. You want to close every browser window opened during the test.

## **3. Visual difference**

**Using&#x20;**`close()`

**Google**

Remains open

**YouTube**

Closes

**Using&#x20;**`quit()`

**Google**

Closes

**YouTube**

Closes

## **4. Complete Java program**

Let's open two browser windows and understand the difference.

Create a Java class named `CloseVsQuit.java`.

```

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseVsQuit {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Open another browser window
        driver.switchTo().newWindow(
            org.openqa.selenium.WindowType.WINDOW
        );

        // Open YouTube in the new window
        driver.get("https://www.youtube.com");

        // Close only the current window (YouTube)
        driver.close();

        System.out.println("Current window closed");

        // End the remaining browser session
        driver.quit();

        System.out.println("Entire browser session closed");
    }
}

```

### **Understand the execution**

| Step | Action               | Result                         |
| ---- | -------------------- | ------------------------------ |
| 1    | `new ChromeDriver()` | Chrome opens                   |
| 2    | `get(Google)`        | Google opens                   |
| 3    | `newWindow(WINDOW)`  | New window opens               |
| 4    | `get(YouTube)`       | YouTube opens                  |
| 5    | `close()`            | YouTube window closes          |
| 6    | `quit()`             | Remaining Google window closes |

**Important:** After `close()`, if you have closed the only window, the WebDriver session may no longer have a usable window. Calling `quit()` afterward is still a good cleanup practice.

## **5. Main differences – Interview table**

| `close()`                         | `quit()`                          |
| --------------------------------- | --------------------------------- |
| Closes current window             | Closes all session windows        |
| Does not necessarily end session  | Ends WebDriver session            |
| Other windows may remain          | All session windows close         |
| Used to close a particular window | Used to finish browser automation |

## **6. Interview questions**

**Q1. What is the difference between close() and quit()?**

Interview answer:

"`close()` closes the currently focused browser window, whereas `quit()` closes all browser windows associated with the WebDriver session and terminates the session."

**Q2. Which command should we generally use at the end of an automation script?**

`driver.quit()`, because it terminates the entire browser session and releases associated resources.

**Q3. Can we continue using WebDriver after quit()?**

No. The session has ended. You need to create a new WebDriver instance.

## **7. Test your understanding**

**1. Which command closes only the current browser window?**

quit()

close()

refresh()



**2. You have three browser windows. Which command closes all three?**

close()

back()

quit()



**3. Which command is normally used at the end of an automation script?**

driver.quit()

driver.back()

driver.get()



**4. Can you continue using the same WebDriver session after quit()?**

Yes

No



