# SauceDemo Automation Test Project

## Project Overview

This project is a **complete end-to-end automation testing framework** developed for the **SauceDemo** website using **Java**. It follows best practices such as **Page Object Model (POM)**, **BDD with Cucumber**, and structured test execution with **TestNG**.

The project is hosted on **GitHub** and includes source code, execution reports, and a demo video showcasing the automation run.

---

## Tools & Technologies Used

* **Programming Language:** Java
* **Automation Framework:** Selenium WebDriver
* **Test Framework:** TestNG
* **BDD Framework:** Cucumber
* **Build Tool:** Maven
* **Design Pattern:** Page Object Model (POM)
* **Reporting:**
    * Allure Report (.html)
* **Version Control:** Git & GitHub

---

## Repository Structure

```
project-root
│
├── src
│   ├── main
│   │   └── java
│   │                 
│   │
│   └── test
│       ├── java
│       │   ├── runners   
            ├── pages       
│       │   ├── stepdefinitions 
│       │   └── utils 
          
│       │
│       └── resources
│           ├── features         
│           
│
├── target
│   ├── cucumber-report.html      
│   
│
│
├── pom.xml                      
└── README.md                   
```

---

## Setup Instructions

### ️ Clone the Repository

```bash
git clone <https://github.com/farahramzy/WebTestingGraduationProject.git>
make sure you are on branch "master" not main
```

### Install Dependencies

Make sure **Maven** is installed, then run:

```bash
mvn clean install
```

## Test Execution Commands

### Run All Tests

```bash
mvn test
```

##  Reports

### Allure Report

To generate and view Allure report:

```bash
mvn allure:serve
```


##  Demo Video

A recorded video of the automation test execution is included in the repository:

```
https://drive.google.com/file/d/1rgEAQuCbJ5nK6nhF5GguoVFoM75ZXLyc/view?usp=sharing
```

---

## Test Coverage

The automation suite covers:

* User login (valid & invalid scenarios)
* Adding first product to cart
* Adding second product to cart
* Add to cart / remove from cart
* CheckOut functionality
* Verify total price calculation functionality
* Locked Out user
* Logout functionality

---

## Best Practices Followed

* Page Object Model (POM)
* Reusable and maintainable code structure
* BDD with readable feature files

---

## Author

**Farah Essam Ramzy**

---



