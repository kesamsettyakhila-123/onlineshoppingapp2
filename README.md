<<<<<<< HEAD
# Akhila Mart - Online Shopping Application (Flipkart Inspired)
> **Full Stack Development 2 (FSD-2) Academic Project with JSP, Servlets, and JDBC**

---

## 🌟 Project Overview
**Akhila Mart** is an online shopping web application built with **Java Server Pages (JSP)**, **Java Servlets**, and **JDBC** based on the MVC (Model-View-Controller) architecture. It emulates the visual styling, navigation, and user experience of **Flipkart**, branded specifically under the name **"Akhila"** (with Flipkart's iconic "Explore Plus" star styling).

---

## 🚀 Key Highlights & Requirements Fulfilled

1. **Brand Identity**:
   - Branded as **Akhila Mart** with Flipkart's royal blue (`#2874f0`), yellow plus star badge (`#ffe500`), and clean e-commerce cards.
   - Flipkart-inspired top header, auto-suggest search bar, category icon row, and interactive promo carousel.

2. **100+ Diverse Products Catalog**:
   - Pre-seeded with **120+ products** across **12 realistic categories**:
     - *Mobiles & Tablets* (Apple iPhone 16 Pro, Galaxy S24 Ultra, OnePlus 12, Pixel 9...)
     - *Laptops & Electronics* (MacBook Air M3, Dell XPS 15, HP Pavilion, Legion 5...)
     - *Audio & Wearables* (Sony WH-1000XM5, AirPods Pro, boAt, Apple Watch 10...)
     - *Men's Fashion* (Levi's Jeans, Puma Hoodies, Allen Solly Shirts, Woodland...)
     - *Women's Fashion* (Biba Kurtas, Manyavar Banarasi Sarees, Zara Dresses...)
     - *Footwear* (Nike Air Jordan 1, Adidas Ultraboost, Woodland Boots, Crocs...)
     - *Home & Kitchen* (Philips Air Fryer, Prestige Mixer, Kent RO, SleepyCat...)
     - *Major Appliances* (LG 55" OLED TV, Samsung Refrigerator, IFB Washing Machine...)
     - *Grocery & Gourmet* (Happilo Almonds, Nescafé Gold, Borges Olive Oil, Cadbury...)
     - *Beauty & Personal Care* (Philips Trimmer, The Derma Co, Titan Skinn Perfume...)
     - *Sports & Fitness* (Boldfit Dumbbells, Yonex Astrox Racket, Nivia Football...)
     - *Books & Stationery* (Atomic Habits, The Psychology of Money, Clean Code...)

3. **Shopping Cart Management**:
   - **View all added items**: Dedicated Flipkart-style Cart page (`/cart` / `cart.jsp`).
   - Displays product thumbnail, title, seller details ("Akhila Retail"), item price, original MRP, and discount percentage.
   - **Quantity Controls**: `[-]` decrement and `[+]` increment stepper buttons.
   - **Remove items**: 1-click removal with instant cart recalculation.
   - **Sticky Price Details Sidebar**:
     - Total MRP
     - Discount on MRP
     - Delivery Charges (FREE delivery for orders > ₹500)
     - Total Amount Payable
     - Flipkart-style green savings notification banner.
   - **Order Placement**: Multi-step checkout with delivery address and payment modes (Cash on Delivery, UPI, Cards).

4. **Role-Based Admin Protection**:
   - **"Only Admin can add and Admin can delete the product"**:
   - Admin access is protected by role-checking guards in [`AdminServlet`](src/main/java/com/akhilakart/controller/AdminServlet.java).
   - Customers or unauthenticated guests attempting to access `/admin` or delete products are redirected with an **Access Denied** alert.
   - **Admin Features**:
     - Real-time catalog metrics (Total Products, Categories, Low Stock alerts, Orders).
     - **Add Product Modal**: Form with live discount preview, image URL, category dropdown, price, and stock.
     - **Delete Product**: Product management table with instant delete confirmation dialogues.

---

## 💻 Technology Stack

| Layer | Technology |
|---|---|
| **Frontend** | JSP 3.0, JSTL (Jakarta Standard Tag Library), HTML5, Vanilla CSS3, JavaScript |
| **Backend / Controllers** | Java Servlets (Jakarta EE 10 / Servlet 6.0) |
| **Architecture** | MVC (Model - View - Controller) with DAO pattern |
| **Database** | Embedded H2 Database (File-backed in `./data/akhiladb`, zero manual setup needed) |
| **Server** | Embedded Apache Tomcat 10.1 (Runs standalone without external Tomcat installation) |
| **Build Tool** | Apache Maven 3.9+ |
| **Java Version** | JDK 17 to JDK 27 |

---

## 🔑 Login Credentials

| Role | Username | Password | Permissions |
|---|---|---|---|
| **Administrator** | `admin` | `admin123` | Full access: View, Add products, Delete products, Manage catalog |
| **Customer** | `user` | `user123` | Browse 100+ items, search/filter, Add to Cart, adjust quantities, Checkout |

*(Note: The login page also features **1-Click Quick Demo Login** buttons for instant testing!)*

---

## 🏃 How to Run the Project

### Option 1: 1-Click Execution (Windows)
Double-click [`run.bat`](run.bat) in the project root.

### Option 2: Using Maven Command Line
```powershell
mvn compile exec:java
```

Once started, open your web browser and visit:
👉 **`http://localhost:8085/home`** (or `http://localhost:8085/`)

---

## 📁 Project Directory Structure

```
onlineshoppingapp2/
│
├── pom.xml                               # Maven project configuration & dependencies
├── run.bat                               # Double-click launcher for Windows
├── README.md                             # Complete project documentation
│
├── src/main/java/com/akhilakart/
│   ├── Main.java                         # Standalone Tomcat server launcher
│   │
│   ├── model/                            # Data Models (POJOs)
│   │   ├── Product.java                  # Product entity
│   │   ├── User.java                     # User / Admin entity
│   │   ├── CartItem.java                 # Cart Item entity
│   │   └── Order.java                    # Customer Order entity
│   │
│   ├── dao/                              # Data Access Objects (JDBC)
│   │   ├── DBConnection.java             # Database connection manager
│   │   ├── DatabaseInitializer.java      # Table creation & 120+ products seeder
│   │   ├── ProductDAO.java               # Product CRUD, filters, search
│   │   ├── UserDAO.java                  # User auth and registration
│   │   ├── CartDAO.java                  # Cart operations
│   │   └── OrderDAO.java                 # Order placement
│   │
│   └── controller/                       # Java Servlets (MVC Controllers)
│       ├── HomeServlet.java              # Homepage router (/home)
│       ├── ProductServlet.java           # Catalog & Product detail (/products, /product)
│       ├── CartServlet.java              # Shopping cart controller (/cart)
│       ├── AdminServlet.java             # Admin dashboard, Add & Delete (/admin)
│       ├── AuthServlet.java              # Login, Logout, Register (/login, /logout)
│       └── CheckoutServlet.java          # Order placement (/checkout)
│
└── src/main/webapp/                      # Web Presentation (JSP & Static Assets)
    ├── WEB-INF/
    │   └── web.xml                       # Deployment descriptor & servlet mappings
    ├── css/
    │   └── style.css                     # Flipkart styling (Blue/Yellow theme)
    ├── js/
    │   └── app.js                        # Carousel, modals, confirmation alerts
    ├── includes/
    │   ├── navbar.jsp                    # Navigation header with live cart count
    │   └── footer.jsp                    # Footer
    ├── index.jsp                         # Homepage (Deals of the day, categories)
    ├── products.jsp                      # Catalog (100+ items, filters, sorting)
    ├── product-detail.jsp                # Product view with specs & bank offers
    ├── cart.jsp                          # Flipkart Cart with live breakdown
    ├── checkout.jsp                      # Delivery address & payment selection
    ├── order-success.jsp                 # Order confirmation & invoice
    ├── admin.jsp                         # Admin control panel (Add / Delete)
    └── login.jsp                         # Customer & Admin login with demo buttons
```

---

## 🗄️ Database Schema

- **`users`**: `(id, username, password, full_name, email, role)`
- **`products`**: `(id, name, category, brand, price, original_price, discount_percent, image_url, description, rating, reviews_count, stock, assured)`
- **`cart`**: `(id, user_id, product_id, quantity)`
- **`orders`**: `(id, order_id, user_id, customer_name, delivery_address, phone_number, total_amount, payment_method, status, created_at)`
=======
# onlineshoppingapp2
OnlineShopping web application
>>>>>>> 04a039b8ab83ee3baa4ec1f9b2945c33d5222f7a
