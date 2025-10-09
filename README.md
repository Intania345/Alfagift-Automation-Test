# Alfagift-Automation-Test
this repository for save all codes for QA Technical Test in Alfagift. 
It covers automation for both **API** and **Mobile (Android only)** platforms using:
- JAVA programming language
- JAVA JDK 24.0.2  
- Appium 2.17.1
- Apache Maven 3.9.11 
- Cucumber BDD Framework 
- IntelliJ IDE

With following dependencies:
- selenium-java 4.18.1
- appium java-client 9.1.0
- cucumber-java 7.16.1
- cucumber-core 7.16.1
- cucumber-junit 7.16.1
- failsafe 3.3.2
- rest-assured 5.4.0
- jackson-databind 2.17.0
- junit 4.13.2

## Automated Scenario
**The scenario automated in this script is:**
<br>
#### Mobile Automation - Sauce Labs app :
Feature: Purchase Sauce Labs Items <br>
&nbsp;&nbsp;&nbsp;&nbsp;Scenario: User can purchase Sauce Labs Items
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Given The app is launched and user can login to app
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;When  User select items
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;And   User verify carts page and proceed to checkout
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;And   User fill out the checkout information
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;And   User finish the checkout step
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Then  The order is placed successfully
<br><br>
Note >> The record documentation here : https://drive.google.com/file/d/1ZXn6TXrM9QiOK3uNKt2wNQWeD4wvtDNn/view?usp=sharing
<br><br>     

#### API Automation (fakerapi) :
Feature: Verify following response data persons endpoint <br>
&nbsp;&nbsp;&nbsp;&nbsp;Scenario: Verify the value of total data should return the expected amount “10”
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Given User sets API endpoint with query parameters
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;When  User sends GET request to api v2 persons
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Then  Response should have status code 200
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;And   Total data should be 10
<br><br>
&nbsp;&nbsp;&nbsp;&nbsp;Scenario: Verify each person’s gender should return the expected value “male”
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Given User sets API endpoint with query parameters
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;When  User sends GET request to api v2 persons
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Then  Response should have status code 200
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;And   Each gender of persons should be "male"
<br><br>
&nbsp;&nbsp;&nbsp;&nbsp;Scenario: Verify each person’s birthday should return the value between the given birthday_start, and birthday_end
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Given User sets API endpoint with query parameters
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;When  User sends GET request to api v2 persons
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Then  Response should have status code 200
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;And   Each birthday of persons should be between "1990-01-01" and "2000-12-31"
<br><br>
Note >> The record documentation here : https://drive.google.com/file/d/1LBzbGRWxgoVoh7rxjoCauAOOUR9E37UP/view?usp=sharing
<br><br>

#### Mobile Automation - Alfagift app :
Feature: Verify the app works <br>
&nbsp;&nbsp;&nbsp;&nbsp;Scenario: Login with unregistered account
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Given Launch the app and go to login page
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;When  Login with unregistered account
<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Then  Get error validation
<br><br>
Note >> The record documentation here : https://drive.google.com/file/d/1yxjZJ7FC2eIBtyIE4GwiFj0BdJ6M-Rim/view?usp=sharing
<br><br>


## Project Structure
```
Alfagift-Automation-Test
├── api-automation-second-case/
│   ├── src/                
|       ├── test/        
|           ├── java/           
|               ├── controller/
|                   ├── PersonController.java
|               ├── features/
|                   ├── persons_api.feature
|               ├── model/
|                   ├── Person.java
|               ├── runner/
|                   ├── APITestRunner.java
|               ├── stepDefinitions/
|                   ├── PersonAPISteps.java
|               ├── view/s
|                   ├── APIResponseValidator.java
|       ├── target/
|       ├── pom.xml
├── bdd-automation-third-case/
│   ├── src/
|       ├── main/        
|           ├── java/           
|               ├── pages/
|                   ├── loginPage.java               
|       ├── test/        
|           ├── java/           
|               ├── features/
|                   ├── alfagift.feature
|               ├── runner/
|                   ├── bddRunner.java
|               ├── stepDefinitions/
|                   ├── alfagiftSteps.java
|               ├── utility/
|                   ├── config.java
|       ├── target/
|       ├── pom.xml
├── mobile-automation-first-case/
│   ├── src/
|       ├── main/        
|           ├── java/           
|               ├── pages/
|                   ├── CartPage.java
|                   ├── CheckoutPage.java
|                   ├── LoginPage.java
|                   ├── ProductPage.java               
|       ├── test/        
|           ├── java/           
|               ├── features/
|                   ├── purchase_items.feature
|               ├── runner/
|                   ├── TestRunner.java
|               ├── stepDefinitions/
|                   ├── PurchaseItemsSteps.java
|               ├── utility/
|                   ├── configurations.java
|       ├── target/
|       ├── pom.xml           
│   └── ...
├── Database Query - Mutiara Intania.pdf
├── requirements.txt
└── README.md
```


## Environment Setup
**Make sure the following tools are installed:**
- IntelliJ IDE >> https://www.jetbrains.com/idea/download/?section=windows
- Android Studio >> https://developer.android.com/studio/install?hl=id
- Java >> https://www.oracle.com/java/technologies/downloads/
- Maven >> https://maven.apache.org/download.cgi
- Node.js >> https://nodejs.org/en/download
- Appium Server >> https://appium.io/docs/en/2.0/quickstart/install/
- Android SDK Platform Tools >> https://developer.android.com/tools/releases/platform-tools?hl=id
- Android Emulator or Real Device (for Mobile test)
- Alfagift mobile app >> https://play.google.com/store/apps/details?id=com.alfamart.alfagift&hl=id
- Sauce Labs mobile app >> https://github.com/saucelabs/sample-app-mobile/releases

## Install Dependencies and How to Run the Script
**After installation, make sure the following steps are correct:**
- Clone the repository : https://github.com/Intania345/Alfagift-Automation-Test.git
- Adding 'ANDROID_HOME' and 'MAVEN_HOME' in environment variables
- Start Appium Server in terminal with code 
  ```bash
  appium -p 4723 --allow-cors
  ```
- Launching mobile app using the appium or connect the real device with USB Debugging
- Install apk of Alfagift and Sauce Labs mobile app in device
- Open terminal and type 'adb devices' for check the device are whether connect or not yet
- Install dependencies of packages that mentioned before in advance
- Open the project 
- Go to the folder such as mobile-automation-first-case
- Find the folder .src > .test > .java > .runner. Then open runner file.java
- Click or the press Play button on the top bar
- Waiting until the project running

## Reporting
   All test executions are integrated with Cucumber Report and will be save temporary for 24 hours only.


<br><br>This is the end of the files. <br>
Thank you.

