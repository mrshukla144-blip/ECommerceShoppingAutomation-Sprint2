# E-commerce Shopping Website Automation

Automation practice project based on the supplied Selenium + TestNG mini-project reference, adapted to an e-commerce shopping workflow.

## Practice website
https://www.saucedemo.com/

## Demo account
Username: standard_user
Password: secret_sauce

Use this public demo account only. Do not enter real personal or payment information.

## Requirements
- JDK 17 or later
- Eclipse IDE for Java Developers
- Google Chrome
- Internet connection for Maven dependencies

## Import into Eclipse
1. Extract this ZIP file.
2. Open Eclipse → File → Import.
3. Select Maven → Existing Maven Projects → Next.
4. Browse to the extracted `EcommerceShoppingAutomation` folder.
5. Select `pom.xml` and click Finish.
6. Right-click the project → Maven → Update Project → OK.
7. Wait for dependencies to download.

## Run
Right-click `src/test/resources/testng.xml` → Run As → TestNG Suite.

## Test modules
- LoginTest: valid and invalid login checks
- ProductTest: inventory page and product display
- CartTest: add/remove products and cart count
- CheckoutTest: checkout form and order completion
- ShoppingEndToEndTest: complete shopping journey

TestNG results appear in Eclipse. Maven Surefire reports are saved in `target/surefire-reports`.

Note: The practice site is a public demo. Its interface or availability may change. We will inspect failures and update locators if needed.
