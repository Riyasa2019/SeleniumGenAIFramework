# 🚀 Selenium + GenAI QA Automation Framework

## 📌 Project Overview

This project is an end-to-end automation testing framework built using **Selenium WebDriver, Java, and TestNG**.
It automates a complete user flow on an e-commerce application and integrates **GenAI-based validation** to verify UI data intelligently.

---

## 🧪 Application Under Test

* URL: https://www.saucedemo.com/
* Type: E-commerce demo application

---

## ⚙️ Tech Stack

* Java
* Selenium WebDriver
* TestNG
* Maven
* Page Object Model (POM)
* GenAI (Mock-based validation)

---

## 📂 Project Structure

```
SeleniumGenAIFramework/
│
├── base/
├── pages/
├── utils/
├── tests/
├── pom.xml
├── testng.xml
├── README.md
```

---

## 🔥 Features Implemented

* ✅ Login Automation
* ✅ Product Selection & Add to Cart
* ✅ Checkout Flow
* ✅ End-to-End Test Execution
* ✅ Page Object Model (POM) Design
* ✅ Reusable Utilities (Driver, Wait, Screenshot)
* ✅ GenAI-based Validation (Product Name Validation)

---

## 🤖 GenAI Integration

This framework includes a **GenAI utility** to validate product data dynamically.

Example:

* Extract product name from UI
* Send to AI logic
* Validate response (YES / NO)

> Note: Currently implemented using mock logic. Can be extended to real OpenAI API.

---

## ▶️ How to Run the Project

### 1. Clone the repository

```
git clone <your-repo-link>
```

### 2. Open in IDE (IntelliJ / VS Code / Eclipse)

### 3. Run using TestNG

* Right click on `testng.xml`
* Click **Run**

---

## 📊 Test Scenarios Covered

* Login with valid credentials
* Add product to cart
* Proceed to checkout
* Validate product using GenAI
* Complete end-to-end flow

---

## 🎯 Key Highlights

* Designed using scalable **Page Object Model**
* Integrated **AI-based validation layer**
* Clean and maintainable structure
* Suitable for modern QA roles including **GenAI Testing**

---

## 🚀 Future Enhancements

* Integrate real OpenAI API
* Add API testing (REST Assured)
* Add CI/CD (Jenkins)
* Cross-browser execution

---

## 👨‍💻 Author

Automation QA Engineer
(Selenium + Java + GenAI Testing)

---
