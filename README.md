# Video Game Store 

A Spring Boot  API for a video game store. 
Customers can browse game categories and products, filter games by category and price, and view and update their account profiles.


## Description of the Project
The Video Game Store API provides the backend for an online store specializing in video games and related products. 
It supports browsing categories and products, searching and filtering the catalog, and managing authenticated users profiles. 
Administrators can manage store categories and products.

## Features

- Game Categories: Browse categories and retrieve category details.
- Game Catalog: View products, including their descriptions, prices, stock, and images.
- Search and Filtering: Filter products by category, price range, and subcategory.
- Account Access: Register and log in to a customer account.
- User Profiles: Authenticated users can view and update their profile details.
- Administrative Management: Administrators can add, update, and delete categories and products.



## User Stories
* As a customer, I want to browse all categories so that I can see the types of items available for sale.
* As a customer, I want to filter products by category or price range so that I can easily find items within my budget.
* As a customer, I want to view detailed information about a product so that I can decide whether to purchase it.
* As a registered customer, I want to log in securely so that my account and personal data remain protected.
* As a registered customer, I want to view my profile details so that I can verify my current address and contact information.
* As a registered customer, I want to update my profile (name, phone, address, and email) so that my order shipping details remain current.

* ## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>
- MySQL Workbench
- Insomnia
### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `../Account-Ledger/pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/YourMainClassName.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'YourMainClassName.main()'.





## Technologies Used

- Java 17
- IntelliJ IDEA
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo




<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](Screenshot2026-12-3032608.png)

![One feature in action](Screenshot 2026-12-31032657.png)

## A piece of code I am proud of
CartItem row = shoppingCartRepository.findByUserIdAndProductId(userId, productId);


        if (row == null) {
            row = new CartItem();
            row.setUserId(userId);
            row.setProductId(productId);
            row.setQuantity(1);
        }
        else {
            row.setQuantity(row.getQuantity() + 1);
        }

        shoppingCartRepository.save(row);
        return getByUserId(userId);

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->
```java


```

## Future Work



-work on the checkout 


## Resources



- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>


## Author



**Nahom Hagos**

## Thanks


Thank you to Raymound ! for teaching me how to code !!!