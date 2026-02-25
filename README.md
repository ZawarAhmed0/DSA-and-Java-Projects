# 💄 Eiman's Cosmetics Gallery

A desktop Point-of-Sale (POS) application for a cosmetics store, built with **Java Swing**. The app lets customers browse cosmetic products, select items and variants, and generate an invoice with tax calculation — all through an intuitive GUI.

---

## 📋 Table of Contents

- [About the Project](#about-the-project)
- [Features](#features)
- [Screenshots](#screenshots)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
  - [Running the Application](#running-the-application)
- [How It Works](#how-it-works)
- [Product Catalogue](#product-catalogue)
- [Future Improvements](#future-improvements)
- [License](#license)
- [Author](#author)

---

## About the Project

**Eiman's Cosmetics Gallery** is a Java Swing-based desktop application designed to simulate a cosmetics shop checkout system. Users are greeted with a welcome screen, then navigate to a product selection page where they can add cosmetic items to their cart. Certain products (Foundation and Lipstick) offer sub-variant selection with image previews. Once the user proceeds to checkout, the application generates an invoice displaying selected products, a product ID, applicable tax, and total price.

This project demonstrates core Java concepts including:

- **Object-Oriented Programming (OOP)** — classes, encapsulation, and modular design
- **GUI Development** — Java Swing components (JFrame, JButton, JLabel, JTextArea)
- **Event Handling** — ActionListener interface for button interactions
- **Multi-Window Navigation** — transitioning between multiple JFrame windows
- **Collections** — ArrayList for dynamic cart management
- **Image Handling** — loading and displaying PNG assets within the GUI

---

## Features

- 🏠 **Welcome Screen** — branded splash/welcome page with a "Proceed" button
- 🛍️ **Product Selection** — six cosmetic product categories to choose from
- 🎨 **Variant Selection** — Foundation (Ivory, Fair, Beige) and Lipstick (Pink, Red, Brown) with product images
- 🧾 **Invoice Generation** — automatic bill calculation with tax and total price
- 🖼️ **Image Assets** — product and logo images integrated into the GUI
- 🪟 **Multi-Window Navigation** — smooth transitions between screens

---

## Screenshots

> _Add your screenshots here after running the application._
>
> Suggested screenshots:
> 1. Welcome Screen (Opening)
> 2. Product Selection Screen
> 3. Foundation Variant Selection
> 4. Lipstick Variant Selection
> 5. Invoice / Bill Screen

---

## Tech Stack

| Technology | Purpose |
|---|---|
| **Java 18** | Core programming language |
| **Java Swing** | GUI framework |
| **Maven** | Build automation and dependency management |
| **Apache NetBeans** | IDE (original development environment) |

---

## Project Structure

```
Cosmetics/
├── pom.xml                          # Maven build configuration
├── README.md                        # Project documentation
├── LICENSE                          # MIT License
├── .gitignore                       # Git ignore rules
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── company/
    │               └── cosmetics/
    │                   ├── Cosmetics.java    # Main entry point
    │                   ├── Opening.java      # Welcome/splash screen
    │                   ├── Frame.java        # Alternate navigation frame
    │                   ├── Products.java     # Product selection screen
    │                   ├── FounType.java     # Foundation variant selector
    │                   ├── LipType.java      # Lipstick variant selector
    │                   ├── Bill.java         # Invoice/bill generator
    │                   ├── Logo.png          # Application icon
    │                   ├── Main.png          # Main background image
    │                   ├── Open.png          # Opening screen image
    │                   ├── Foun.png          # Foundation product image
    │                   └── Lip.png           # Lipstick product image
    └── test/
        └── java/                    # Test directory (placeholder)
```

### Class Descriptions

| Class | Description |
|---|---|
| `Cosmetics.java` | Application entry point. Initialises and displays the welcome screen. |
| `Opening.java` | Welcome screen with branding and a "Proceed" button to navigate to products. |
| `Frame.java` | Alternate navigation frame (secondary entry flow). |
| `Products.java` | Main product catalogue screen. Allows users to select from 6 product categories and proceed to checkout. |
| `FounType.java` | Foundation variant selection screen — offers Ivory, Fair, and Beige shades with a product image. |
| `LipType.java` | Lipstick variant selection screen — offers Pink, Red, and Brown shades with a product image. |
| `Bill.java` | Invoice screen. Displays selected products, product ID, tax, and total price. |

---

## Getting Started

### Prerequisites

- **Java Development Kit (JDK) 18** or higher — [Download here](https://www.oracle.com/java/technologies/javase/jdk18-archive-downloads.html)
- **Apache Maven** — [Download here](https://maven.apache.org/download.cgi)
- A Java IDE (recommended: [Apache NetBeans](https://netbeans.apache.org/), [IntelliJ IDEA](https://www.jetbrains.com/idea/), or [Eclipse](https://www.eclipse.org/))

### Installation

1. **Clone the repository:**

   ```bash
   git clone https://github.com/YOUR_USERNAME/Cosmetics.git
   cd Cosmetics
   ```

2. **Build the project with Maven:**

   ```bash
   mvn clean compile
   ```

### Running the Application

**Option 1 — Using Maven:**

```bash
mvn exec:java -Dexec.mainClass="com.company.cosmetics.Cosmetics"
```

**Option 2 — Using an IDE:**

1. Open the project in your preferred IDE (NetBeans, IntelliJ, Eclipse)
2. Navigate to `Cosmetics.java`
3. Run the `main()` method

**Option 3 — Using the command line:**

```bash
mvn package
java -cp target/classes com.company.cosmetics.Cosmetics
```

---

## How It Works

1. **Welcome Screen** → The application launches with a branded welcome page ("Welcome to Eiman's Cosmetics Gallery"). Click **Proceed** to continue.

2. **Product Selection** → Choose from six cosmetic products: Foundation, Concealer, EyeLiner, Blush, Highlighter, and Lipstick. Each product adds its price to the running total.

3. **Variant Selection** → Selecting Foundation or Lipstick opens a new window displaying shade options with product images.

4. **Checkout** → Click **Proceed to CheckOut** to generate an invoice showing selected items, product ID, tax (PKR 110.50), and the total price including tax.

---

## Product Catalogue

| Product | Price (PKR) |
|---|---|
| Foundation | 4,000 |
| Lipstick | 2,500 |
| Highlighter | 2,000 |
| Blush | 1,800 |
| Concealer | 1,500 |
| EyeLiner | 1,000 |

> **Tax:** PKR 110.50 is added to the total at checkout.

---

## Future Improvements

- [ ] Add quantity selection for each product
- [ ] Implement a proper shopping cart with item removal
- [ ] Add more product categories and variants
- [ ] Persist order history to a database (e.g. SQLite or MySQL)
- [ ] Improve UI layout with modern look-and-feel (e.g. FlatLaf)
- [ ] Add unit tests for billing logic
- [ ] Relocate image assets to a `resources/` directory following Maven conventions
- [ ] Add input validation and error handling

---

## License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

## Author

**Ahmad**

- GitHub: [@YOUR_USERNAME](https://github.com/YOUR_USERNAME)

---

> ⭐ If you found this project useful, give it a star!
