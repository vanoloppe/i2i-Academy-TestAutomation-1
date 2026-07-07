# i2i Test Automation Project

## Theoretical Knowledge

- UI Test Automation is the practice of automating user interface interactions in web or desktop applications to validate behavior quickly and consistently. It is important because it improves regression coverage, reduces repetitive manual testing, and helps teams detect issues earlier in the software development lifecycle.
- Selenium WebDriver is a browser automation tool that controls real web browsers programmatically through browser-specific drivers. It interacts with browsers by sending commands such as opening pages, locating elements, clicking buttons, and reading page content.
- Locators are selectors used to identify web elements reliably, including ID, XPath, and CSS Selector. They are crucial in Selenium because they allow tests to target the correct UI elements consistently and avoid flaky behavior.

## Practical Setup & Automation

### Project setup
- Maven project created with Selenium WebDriver, JUnit 5, REST Assured, and JSON dependencies in pom.xml.
- Selenium login automation test added in src/test/java/ui/SeleniumLoginTest.java.

### Selenium test summary
- The test launches Chrome in headless mode.
- It opens SauceDemo, enters the standard credentials, and clicks the login button.
- The test verifies that the login flow reaches the inventory page or a Swag Labs title.

### Verification
- Maven command: `mvn test`
- Result: 3 tests run, 0 failures, 0 errors, 0 skipped.

## API Automation (REST Assured)

### API test coverage
- Added REST Assured tests in src/test/java/api/RestAssuredApiTest.java.
- Covered GET and POST requests against JSONPlaceholder.
- Added assertions for HTTP status code, response time, and body values.

### Verification
- Maven command: `mvn test`
- Result: 2 API tests passed and 1 UI test passed.

## Performance & Stress Testing (Nginx + Apache JMeter)

### Setup
- Portable Nginx server installed locally under nginx-1.27.0.
- Mock API endpoint configured at http://127.0.0.1:8081/api/mock returning JSON.
- JMeter test plan created in jmeter-test-plan.jmx for a stress scenario with 20 threads and 20 loops.

### Verification
- Nginx endpoint response: `200 OK` with `{"message":"mock-api-ok","status":"ok"}`.
- JMeter summary:
  - Sample count: 400
  - Error count: 0
  - Mean response time: 0.72 ms
  - Throughput: 86.64 requests/sec

### Evidence
- JMeter HTML report generated in jmeter-report/index.html.
- Raw results stored in jmeter-results.jtl.

## Project Files
- pom.xml
- src/test/java/ui/SeleniumLoginTest.java
- src/test/java/api/RestAssuredApiTest.java
- nginx-1.27.0/conf/conf.d/api.conf
- jmeter-test-plan.jmx
- jmeter-report/index.html
