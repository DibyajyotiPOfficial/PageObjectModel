🚀 Overview
This project demonstrates an end-to-end automation flow using Selenium WebDriver, TestNG, and the Page Object Model (POM) design pattern. It automates a Google search for "Facebook", navigates to the Facebook signup page, and fills out the registration form.
🧱 Project Structure
src/
├── Objects/
│   ├── GoogleSearchPage.java
│   └── FacebookPage.java
└── TestScenarios/
    └── TestMethods_GoogleSearch.java
- GoogleSearchPage.java: Encapsulates Google search interactions.
- FacebookPage.java: Encapsulates Facebook signup form actions.
- TestMethods_GoogleSearch.java: Orchestrates the full test flow using TestNG
🛠️ Technologies Used
- Java 17
- Selenium WebDriver 4.35.0
- TestNG
- ChromeDriver
- WebDriverManager
- Maven (optional)
🧪 Test Flow
- Launches Chrome and opens Google.
- Searches for "Facebook".
- Clicks the Facebook link from search results.
- Clicks "Create New Account".
- Fills in:
- First name
- Last name
- Date of birth
- Gender
- Mobile number
- Password
- Submits the signup form.
🛡️ CAPTCHA Handling
If Google detects automated traffic and shows a CAPTCHA, the test will skip affected steps using:
throw new SkipException("CAPTCHA detected. Skipping...");
📸 Screenshots (Optional)
You can integrate screenshot capture using:
File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
🤝 Contributing
Feel free to fork the repo, raise issues, or submit pull requests to improve the automation flow or add new test scenarios
🙋‍♂️ Author
Dibyajyoti P
GitHub: @DibyajyotiPOfficial

