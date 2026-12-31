# e-grocery store application

An e-grocery store application is a digital platform—available via mobile app or web browser—that allows shoppers to browse, select, and purchase food products online for home delivery.
A user can browse products, filter by category or price, manage a shopping cart, update their user profile and place orders.
It has got transparent pricing as prices are shown real time as and when they are added or updated.

## Core Features & Architecture

* **Product Catalog & Search (Phases 1 & 2):** Supports retrieving full product lists, filtering by category, subcategory, and min/max price ranges, and enforcing role-based access control so administrators can add or remove categories while standard users cannot.

* **Persistent Shopping Cart (Phase 3):** Uses the logged-in user's identity (Principal) across controller, service, and repository layers to view full cart details, add items (incrementing quantities if already present), update item counts (or remove items if set to zero or below), and clear the cart.

* **User Profile Management (Phase 4):** Authenticates users so they can retrieve and update their own profile information.

* **Checkout & Order Processing (Phase 5):** Converts the active items in a user's shopping cart into a completed order and clears the cart.

* **Front-End Integration:** Connects the back-end API to a browser-based storefront (`capstone-client-grocery-store`) for visual browsing, login, price filtering, and cart management.

## Datamodel

![Screenshot](Screenshot_datamodel.png)

## User Stories

### Account & Profile Management
* As a user of this application, I want to register an account and log in with my credentials so that I can access my personalized shopping experience
* As a user of this application, I want to view and update my personal profile information (such as my first and last name) so that my account details stay accurate
* As a user of this application, I want the system to verify my identity before updating a profile so that no one else can modify my account details

### Shopping Cart Operations
* As a user of this application, I want to view my current shopping cart with full product details so that I can review the items I plan to buy
* As a user of this application, I want to add products to my shopping cart—automatically increasing the quantity if the item is already there—so that I can easily build my grocery list
* As a user of this application, I want to update the quantity of an item in my cart (and have it automatically removed if I set the quantity to zero or less) so that I can adjust my order before buying
* As a user of this application, I want to clear all items from my shopping cart at once so that I can start fresh whenever needed

### Checkout & Orders (Phase 5)
* As a user of this application, I want to check out the items in my shopping cart so that I can turn my cart into a completed order and empty my cart for future shopping

### Product Discovery & Filtering
* As a visitor of this application, I want to view the complete list of available grocery products—not just featured items—so that I can see everything the store offers
* As a visitor of this application, I want to filter products by category, subcategory, minimum price, maximum price, and price range so that I can quickly find items within my budget

### Category & Inventory Management
* As an administrator of this application, I want to add, update, and remove product categories—while restricting standard users from doing so—so that I can keep the store catalog organized
* As an administrator of this application, I want to update product details, including stock quantities, and have those inventory changes persist in the database so that shoppers see accurate availability


## Setup

### Prerequisites
* Java 27 (Amazon Corretto), the version used in class
* IntelliJ IDEA Community Edition: <https://jetbrains.com> 
* InSomnia tool

### Running the application
1. In IntelliJ: File > Open, pick the project folder, press Open
2. Wait for IntelliJ to finish indexing (progress bar at the bottom) 
3. Open `capstone-api-starter/src/main/java/ECommerceApplication.java`
4. Right-click inside the file and choose Run 'ECommerceApplication.main()'

## Technologies Used

* Java 27
* IntelliJ IDEA 
* InSomnia 
* Swagger for running API’s

## Demo

![Screenshot](Screenshot_Grocerystorefront.png)

![Screenshot](Screenshot_Shoppingcart.png)

## A piece of code I am proud of

* **Authenticated Shopping Cart Logic:** Authentication via Spring Security’s Principal object was a new concept in Capstone 3, and the ShoppingCartController uses it to securely identify who is logged in without relying on a user ID passed in the URL.

* **Profile Ownership Safety Check (Profile Controller):** Showing how one verified that the submitted profile's userId matches the authenticated principal’s user ID before allowing an update demonstrates defensive programming and attention to expected behavior beyond basic requirements.

## Future Enhancements

* **Delivery Address Integration** Expand the checkout and profile features so users can save a delivery address to their profile and automatically post it during checkout.

* **Inventory Stock Validation** Connect checkout with product stock counts so inventory automatically decrements when an order is placed and prevents users from ordering out-of-stock items.

## Resources

* Week 10: Working with JDBC, Week 11: REST APIs and SpringBoot

## Author

**Prem Annamalai**

## Thanks

* Thank you to Mr. Matt C for providing valuable feedback
