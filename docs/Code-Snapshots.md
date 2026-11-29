# Code Snapshots

Syntax-highlighted snapshots of the project's source files, rendered from the real code. The full, copyable source is in [`src/test/java/Automation_Project_2/`](../src/test/java/Automation_Project_2/).

---

## 1. Test class: `Amazon_Test.java`

Starts Chrome with custom options, runs the six prioritised tests in order and closes the browser at the end.

![Amazon_Test.java](images/code-test-class.png)

---

## 2. Page object: `Amazon_PageObject.java` (locators and basic actions)

Declares the web elements with `@FindBy` XPath locators and provides the search, filter, scroll and open-product actions.

![Amazon_PageObject.java, locators and basic actions](images/code-page-object-1.png)

---

## 3. Page object: `ATC_And_Buy` method

Switches to the new browser tab, adds the product to the cart, searches for a laptop, opens the cart and clicks **Proceed to Buy**.

![Amazon_PageObject.java, ATC_And_Buy method](images/code-page-object-2.png)

---

[Back to the README](../README.md)
