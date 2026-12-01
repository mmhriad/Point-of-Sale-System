<h1 align="center">🛒 Point of Sale System</h1>

<p align="center">
  A desktop Point of Sale (POS) application built with <b>Java</b>, <b>JavaFX</b> and <b>MySQL</b>.<br>
  Manage products, inventory, sales and billing through a clean, easy-to-use interface.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/JavaFX-UI-blue" alt="JavaFX">
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white" alt="Maven">
</p>

---

## 📖 About

**Point of Sale System** is a desktop application for small shops and retail stores. It replaces manual record-keeping with a simple digital system for handling daily sales, keeping track of stock, and generating bills for customers. All data is stored in a MySQL database, and the user interface was designed with SceneBuilder.

## ✨ Features

- **Product Management**: add, update, delete and search products
- **Inventory Tracking**: keep stock quantities up to date automatically after each sale
- **Sales & Billing**: add items to a cart, calculate totals and complete transactions
- **Sales Records**: every transaction is saved to the database for later review
- **Persistent Storage**: all data is stored safely in MySQL
- **User-Friendly GUI**: clean JavaFX interface designed with SceneBuilder

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Core application logic |
| JavaFX | Desktop user interface |
| SceneBuilder | Designing FXML screens |
| MySQL | Database |
| JDBC (MySQL Connector/J) | Connecting Java to MySQL |
| Maven | Build and dependency management |
| IntelliJ IDEA | Development environment |

## 📁 Project Structure

```
Point-of-Sale-System/
├── src/
│   └── main/
│       ├── java/          # Java source code (controllers, models, database connection)
│       └── resources/     # FXML layouts, CSS and images
├── .mvn/wrapper/          # Maven wrapper files
├── mvnw / mvnw.cmd        # Maven wrapper scripts (no Maven install needed)
├── pom.xml                # Project dependencies and build configuration
└── README.md
```

## 🚀 Getting Started

### Prerequisites

Make sure you have these installed:

- [JDK 17 or newer](https://adoptium.net/)
- [MySQL Server 8.0+](https://dev.mysql.com/downloads/mysql/)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/) (recommended)

### 1. Clone the repository

```bash
git clone https://github.com/mmhriad/Point-of-Sale-System.git
cd Point-of-Sale-System
```

### 2. Set up the database

Open MySQL and create the database:

```sql
CREATE DATABASE pos_db;
```

If a `schema.sql` file is included in the repository, import it to create the tables:

```bash
mysql -u root -p pos_db < schema.sql
```

### 3. Configure the database connection

Open the database connection class in `src/main/java` and update the URL, username and password to match your MySQL setup:

```java
String url = "jdbc:mysql://localhost:3306/pos_db";
String user = "root";
String password = "your_password";
```

### 4. Run the application

**Using IntelliJ IDEA:**
1. Open the project folder in IntelliJ.
2. Wait for Maven to download all dependencies.
3. Open the Maven panel (right side) → **Plugins → javafx → javafx:run**.

**Using the terminal:**

```bash
# Windows
mvnw.cmd clean javafx:run

# macOS / Linux
./mvnw clean javafx:run
```

## 📸 Screenshots

> Screenshots coming soon.

<!--
To add screenshots: create a folder named "screenshots" in the project root,
put your images in it, then replace the line above with lines like:

![Login Screen](screenshots/login.png)
![Dashboard](screenshots/dashboard.png)
![Billing](screenshots/billing.png)
-->

## 🔮 Future Improvements

- Printable PDF receipts
- Barcode scanner support
- Daily, weekly and monthly sales reports with charts
- Multiple user roles (Admin / Cashier)
- Low-stock alerts

## 🤝 Contributing

Contributions, issues and suggestions are welcome!

1. Fork the repository
2. Create a new branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m "Add your feature"`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

## 👤 Author

**mmhriad**
- GitHub: [@mmhriad](https://github.com/mmhriad)

---

<p align="center">⭐ If you found this project useful, consider giving it a star!</p>
