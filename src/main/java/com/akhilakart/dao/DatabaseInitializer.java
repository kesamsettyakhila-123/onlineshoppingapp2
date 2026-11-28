package com.akhilakart.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initializeDatabase() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // Create users table
            stmt.execute("CREATE TABLE IF NOT EXISTS users ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "username VARCHAR(50) UNIQUE NOT NULL, "
                    + "password VARCHAR(100) NOT NULL, "
                    + "full_name VARCHAR(100) NOT NULL, "
                    + "email VARCHAR(100), "
                    + "role VARCHAR(20) DEFAULT 'CUSTOMER'"
                    + ")");

            // Create products table
            stmt.execute("CREATE TABLE IF NOT EXISTS products ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "name VARCHAR(255) NOT NULL, "
                    + "category VARCHAR(100) NOT NULL, "
                    + "brand VARCHAR(100) NOT NULL, "
                    + "price DOUBLE NOT NULL, "
                    + "original_price DOUBLE NOT NULL, "
                    + "discount_percent INT DEFAULT 0, "
                    + "image_url VARCHAR(1000) NOT NULL, "
                    + "description CLOB, "
                    + "rating DOUBLE DEFAULT 4.0, "
                    + "reviews_count INT DEFAULT 10, "
                    + "stock INT DEFAULT 50, "
                    + "assured BOOLEAN DEFAULT TRUE"
                    + ")");

            // Create cart table
            stmt.execute("CREATE TABLE IF NOT EXISTS cart ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "user_id INT NOT NULL, "
                    + "product_id INT NOT NULL, "
                    + "quantity INT DEFAULT 1"
                    + ")");

            // Create orders table
            stmt.execute("CREATE TABLE IF NOT EXISTS orders ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "order_id VARCHAR(50) NOT NULL, "
                    + "user_id INT NOT NULL, "
                    + "customer_name VARCHAR(100) NOT NULL, "
                    + "delivery_address VARCHAR(500) NOT NULL, "
                    + "phone_number VARCHAR(20) NOT NULL, "
                    + "total_amount DOUBLE NOT NULL, "
                    + "payment_method VARCHAR(50) NOT NULL, "
                    + "status VARCHAR(50) DEFAULT 'CONFIRMED', "
                    + "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                    + ")");

            // Seed default users if none
            ResultSet rsUser = stmt.executeQuery("SELECT COUNT(*) FROM users");
            if (rsUser.next() && rsUser.getInt(1) == 0) {
                stmt.execute("INSERT INTO users (username, password, full_name, email, role) VALUES "
                        + "('admin', 'admin123', 'Akhila Admin', 'admin@akhilakart.com', 'ADMIN'), "
                        + "('user', 'user123', 'Demo Customer', 'customer@akhilakart.com', 'CUSTOMER')");
                System.out.println("Default users seeded: admin/admin123 & user/user123");
            }

            // Check if 100+ products need to be seeded
            ResultSet rsProd = stmt.executeQuery("SELECT COUNT(*) FROM products");
            if (rsProd.next() && rsProd.getInt(1) < 100) {
                System.out.println("Seeding 100+ products catalog for Akhila Mart...");
                seedProducts(conn);
                System.out.println("Successfully seeded products catalog!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void seedProducts(Connection conn) {
        String insertSql = "INSERT INTO products (name, category, brand, price, original_price, discount_percent, image_url, description, rating, reviews_count, stock, assured) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
            // Helper to insert
            Object[][] products = getInitialProducts();
            for (Object[] p : products) {
                String name = (String) p[0];
                String category = (String) p[1];
                String brand = (String) p[2];
                double price = ((Number) p[3]).doubleValue();
                double originalPrice = ((Number) p[4]).doubleValue();
                int discount = (int) Math.round(((originalPrice - price) / originalPrice) * 100);
                String imageUrl = (String) p[5];
                String description = (String) p[6];
                double rating = ((Number) p[7]).doubleValue();
                int reviewsCount = ((Number) p[8]).intValue();
                int stock = ((Number) p[9]).intValue();
                boolean assured = (Boolean) p[10];

                ps.setString(1, name);
                ps.setString(2, category);
                ps.setString(3, brand);
                ps.setDouble(4, price);
                ps.setDouble(5, originalPrice);
                ps.setInt(6, discount);
                ps.setString(7, imageUrl);
                ps.setString(8, description);
                ps.setDouble(9, rating);
                ps.setInt(10, reviewsCount);
                ps.setInt(11, stock);
                ps.setBoolean(12, assured);

                ps.addBatch();
            }
            ps.executeBatch();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Object[][] getInitialProducts() {
        return new Object[][] {
            // === 1. MOBiles & Tablets (10 products) ===
            {
                "Apple iPhone 16 Pro (128 GB) - Natural Titanium", "Mobiles", "Apple",
                119900.0, 129900.0,
                "https://images.unsplash.com/photo-1695048133142-1a20484d2569?w=600&auto=format&fit=crop&q=80",
                "Super Retina XDR display with ProMotion, A18 Pro Bionic chip, 48MP fusion camera with 5x telephoto.",
                4.8, 1420, 45, true
            },
            {
                "Samsung Galaxy S24 Ultra 5G (Titanium Gray, 256GB)", "Mobiles", "Samsung",
                121999.0, 134999.0,
                "https://images.unsplash.com/photo-1610945415295-d9bbf067e59c?w=600&auto=format&fit=crop&q=80",
                "Galaxy AI features, 200MP Quad Telephoto Camera, Snapdragon 8 Gen 3, S-Pen included.",
                4.7, 2890, 60, true
            },
            {
                "OnePlus 12 (Flowy Emerald, 16GB RAM, 512GB Storage)", "Mobiles", "OnePlus",
                64999.0, 69999.0,
                "https://images.unsplash.com/photo-1598327105666-5b89351aff97?w=600&auto=format&fit=crop&q=80",
                "Snapdragon 8 Gen 3, 4th Gen Hasselblad Camera, 5400 mAh Battery with 100W SUPERVOOC charging.",
                4.6, 3100, 75, true
            },
            {
                "Google Pixel 9 (Porcelain, 128 GB)", "Mobiles", "Google",
                74999.0, 79999.0,
                "https://images.unsplash.com/photo-1592750475338-74b7b21085ab?w=600&auto=format&fit=crop&q=80",
                "Engineered by Google with Gemini built-in, advanced 50MP rear camera system and Tensor G4 chip.",
                4.5, 940, 30, true
            },
            {
                "Apple iPad Air 11-inch (M2 Chip, Wi-Fi, 128GB) - Space Gray", "Mobiles", "Apple",
                57900.0, 59900.0,
                "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=600&auto=format&fit=crop&q=80",
                "Stunning Liquid Retina display, Apple M2 chip, Landscape 12MP Ultra Wide front camera with Center Stage.",
                4.9, 1120, 25, true
            },
            {
                "Redmi Note 13 Pro+ 5G (Fusion Purple, 256 GB)", "Mobiles", "Redmi",
                27999.0, 33999.0,
                "https://images.unsplash.com/photo-1580910051074-3eb694886505?w=600&auto=format&fit=crop&q=80",
                "Flagship 200MP OIS camera, 3D Curved 1.5K AMOLED display, IP68 water and dust resistance.",
                4.4, 8560, 110, true
            },
            {
                "Realme 12 Pro+ 5G (Submarine Blue, 128 GB)", "Mobiles", "Realme",
                25999.0, 29999.0,
                "https://images.unsplash.com/photo-1567581935884-3349723552ca?w=600&auto=format&fit=crop&q=80",
                "Periscope portrait camera, luxury watch design by Ollivier Saveo, 120Hz curved vision display.",
                4.3, 4210, 80, true
            },
            {
                "Motorola Edge 50 Fusion (Marshmallow Blue, 256 GB)", "Mobiles", "Motorola",
                22999.0, 25999.0,
                "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=600&auto=format&fit=crop&q=80",
                "Sony LYTIA 700C camera sensor with OIS, IP68 underwater protection, 144Hz 3D curved pOLED display.",
                4.5, 5320, 95, true
            },
            {
                "Samsung Galaxy Tab S9 FE (Wi-Fi, 128 GB, S Pen in-Box)", "Mobiles", "Samsung",
                34999.0, 44999.0,
                "https://images.unsplash.com/photo-1561154464-82e9adf32764?w=600&auto=format&fit=crop&q=80",
                "10.9-inch 90Hz display, IP68 water & dust resistant, bundled S-Pen, dual speakers by AKG.",
                4.6, 2190, 40, true
            },
            {
                "Vivo V30 5G (Andaman Blue, 128 GB)", "Mobiles", "Vivo",
                31999.0, 38999.0,
                "https://images.unsplash.com/photo-1574944985070-8f3ebc6b79d2?w=600&auto=format&fit=crop&q=80",
                "Studio-quality Smart Aura Light Portrait, 50MP Eye AF selfie camera, ultra-slim 3D curved display.",
                4.4, 3840, 50, true
            },

            // === 2. LAPTOPS & COMPUTERS (10 products) ===
            {
                "Apple MacBook Air M3 (13.6-inch, 8GB Unified Memory, 256GB SSD) - Midnight", "Electronics", "Apple",
                104900.0, 114900.0,
                "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=600&auto=format&fit=crop&q=80",
                "Blazing fast 8-core CPU and 10-core GPU, Liquid Retina display, up to 18 hours battery life.",
                4.9, 1840, 35, true
            },
            {
                "Dell XPS 15 (13th Gen Intel Core i7, 16GB DDR5, 1TB SSD, RTX 4050)", "Electronics", "Dell",
                149990.0, 179990.0,
                "https://images.unsplash.com/photo-1588872657578-7efd1f1555ed?w=600&auto=format&fit=crop&q=80",
                "15.6-inch FHD+ InfinityEdge display, CNC machined aluminum chassis, studio sound with quad speakers.",
                4.7, 720, 20, true
            },
            {
                "HP Pavilion 15 (AMD Ryzen 7 7730U, 16GB RAM, 512GB SSD, FHD IPS)", "Electronics", "HP",
                61990.0, 75990.0,
                "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=600&auto=format&fit=crop&q=80",
                "Micro-edge anti-glare display, Audio by B&O, fast charging, backlit keyboard and fingerprint reader.",
                4.5, 3450, 65, true
            },
            {
                "Lenovo Legion 5 Gaming Laptop (AMD Ryzen 7, RTX 4060, 16GB, 1TB SSD)", "Electronics", "Lenovo",
                109990.0, 139990.0,
                "https://images.unsplash.com/photo-1603302576837-37561b2e2302?w=600&auto=format&fit=crop&q=80",
                "16-inch WQXGA 165Hz gaming display, Legion Coldfront 5.0 cooling, 4-zone RGB backlit TrueStrike keyboard.",
                4.8, 1250, 28, true
            },
            {
                "ASUS Vivobook 16X (Intel Core i5-12450H, 16GB, 512GB SSD, FHD+ 120Hz)", "Electronics", "ASUS",
                49990.0, 68990.0,
                "https://images.unsplash.com/photo-1525547719571-a2d4ac8945e2?w=600&auto=format&fit=crop&q=80",
                "16:10 aspect ratio wide display, military grade MIL-STD-810H durability, privacy webcam shield.",
                4.3, 4920, 85, true
            },
            {
                "Logitech MX Master 3S Wireless Performance Mouse", "Electronics", "Logitech",
                8995.0, 10995.0,
                "https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=600&auto=format&fit=crop&q=80",
                "Quiet clicks, 8K DPI track-on-glass sensor, MagSpeed electromagnetic scrolling, USB-C fast charging.",
                4.8, 8920, 140, true
            },
            {
                "Keychron K2 Wireless Mechanical Keyboard (RGB Backlit, Red Switches)", "Electronics", "Keychron",
                7499.0, 9499.0,
                "https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=600&auto=format&fit=crop&q=80",
                "75% compact layout, Mac & Windows compatible, connect up to 3 devices via Bluetooth or wired Type-C.",
                4.7, 3410, 90, true
            },
            {
                "LG 27-inch 4K UHD UltraFine Monitor (IPS, HDR 400, USB-C)", "Electronics", "LG",
                27999.0, 36000.0,
                "https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=600&auto=format&fit=crop&q=80",
                "DCI-P3 95% color gamut, AMD FreeSync, ergonomic height/pivot/tilt adjustable stand.",
                4.6, 1780, 42, true
            },
            {
                "Samsung T7 Shield 1TB Portable SSD (USB 3.2 Gen 2, Rugged)", "Electronics", "Samsung",
                9499.0, 14999.0,
                "https://images.unsplash.com/photo-1597872200969-2b65d56bd16b?w=600&auto=format&fit=crop&q=80",
                "Blazing read/write speeds up to 1050 MB/s, IP65 dust and water resistance, drop resistant up to 3m.",
                4.8, 6420, 120, true
            },
            {
                "Anker 737 Power Bank (PowerCore 24K, 140W Fast Charging)", "Electronics", "Anker",
                11999.0, 15999.0,
                "https://images.unsplash.com/photo-1609592807904-747656911c00?w=600&auto=format&fit=crop&q=80",
                "Ultra-powerful two-way charging with smart digital display, charges laptops, phones and tablets simultaneously.",
                4.7, 1950, 55, true
            },

            // === 3. AUDIO & WEARABLES (10 products) ===
            {
                "Sony WH-1000XM5 Wireless Industry Leading Noise Canceling Headphones", "Audio", "Sony",
                26990.0, 34990.0,
                "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=600&auto=format&fit=crop&q=80",
                "Two processors and 8 microphones for unparalleled noise cancellation, 30 hours battery, ultra comfortable.",
                4.8, 6720, 50, true
            },
            {
                "Apple AirPods Pro (2nd Generation) with MagSafe Case (USB-C)", "Audio", "Apple",
                21900.0, 24900.0,
                "https://images.unsplash.com/photo-1600294037681-c80b4cb5b434?w=600&auto=format&fit=crop&q=80",
                "Up to 2x more active noise cancellation, Adaptive Audio, Personalized Spatial Audio with dynamic head tracking.",
                4.9, 12450, 80, true
            },
            {
                "boAt Airdopes 141 ANC True Wireless Earbuds (42H Playtime)", "Audio", "boAt",
                1499.0, 5990.0,
                "https://images.unsplash.com/photo-1590658268037-6bf12165a8df?w=600&auto=format&fit=crop&q=80",
                "32dB Active Noise Cancellation, Beast Mode 50ms low latency for gaming, ASAP Charge 10 mins = 150 mins.",
                4.2, 45200, 300, true
            },
            {
                "JBL Flip 6 Wireless Portable Bluetooth Speaker (IP67 Waterproof)", "Audio", "JBL",
                9999.0, 13999.0,
                "https://images.unsplash.com/photo-1545454675-3531b543be5d?w=600&auto=format&fit=crop&q=80",
                "2-way speaker system with racetrack-shaped woofer, 12 hours playtime, PartyBoost compatible.",
                4.6, 9840, 110, true
            },
            {
                "Marshall Emberton II Portable Bluetooth Speaker - Black & Brass", "Audio", "Marshall",
                14999.0, 19999.0,
                "https://images.unsplash.com/photo-1543512214-318c7553f230?w=600&auto=format&fit=crop&q=80",
                "30+ hours of portable playtime, iconic rock 'n' roll design, True Stereophonic 360-degree sound.",
                4.7, 3120, 45, true
            },
            {
                "Apple Watch Series 10 (GPS, 46mm) - Jet Black Aluminium", "Wearables", "Apple",
                46900.0, 49900.0,
                "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=600&auto=format&fit=crop&q=80",
                "Biggest and thinnest display yet, sleep apnea notifications, ECG, depth gauge and fast charging.",
                4.9, 2190, 35, true
            },
            {
                "Samsung Galaxy Watch 6 Bluetooth (44mm, Graphite)", "Wearables", "Samsung",
                19999.0, 33999.0,
                "https://images.unsplash.com/photo-1508685096489-7aacd43bd3b1?w=600&auto=format&fit=crop&q=80",
                "Advanced sleep coaching, ECG & blood pressure monitoring, personalized heart rate zones, sapphire crystal.",
                4.5, 4120, 60, true
            },
            {
                "Noise ColorFit Pro 5 Smartwatch (1.85-inch AMOLED, BT Calling)", "Wearables", "Noise",
                2999.0, 7999.0,
                "https://images.unsplash.com/photo-1579586337278-3befd40fd17a?w=600&auto=format&fit=crop&q=80",
                "SoSync Bluetooth calling, post-training workout metrics, rapid SOS feature, 100+ sports modes.",
                4.3, 18900, 220, true
            },
            {
                "OnePlus Bullets Wireless Z2 Bluetooth Neckband", "Audio", "OnePlus",
                1799.0, 2299.0,
                "https://images.unsplash.com/photo-1546435770-a3e426bf472b?w=600&auto=format&fit=crop&q=80",
                "12.4mm bass drivers, 30 hours battery life with 10 minutes quick charge giving 20 hours audio playback.",
                4.4, 34200, 250, true
            },
            {
                "Sony SRS-XB100 Wireless Ultra-Portable Speaker (Extra Bass)", "Audio", "Sony",
                3990.0, 4990.0,
                "https://images.unsplash.com/photo-1518770660439-4636190af475?w=600&auto=format&fit=crop&q=80",
                "Sound Diffusion Processor, 16 hours battery life, built-in mic for hands-free calling, versatile strap.",
                4.5, 5600, 95, true
            },

            // === 4. MEN'S FASHION (10 products) ===
            {
                "Levi's Men's 511 Slim Fit Stretch Denim Jeans - Dark Indigo", "Fashion", "Levi's",
                2499.0, 3999.0,
                "https://images.unsplash.com/photo-1542272604-780c96856592?w=600&auto=format&fit=crop&q=80",
                "Classic 5-pocket styling with zip fly, premium stretch denim offering flexibility and all-day comfort.",
                4.5, 7890, 110, true
            },
            {
                "Puma Men's Graphic Cotton Regular Fit Hoodie - Heather Grey", "Fashion", "Puma",
                1899.0, 3799.0,
                "https://images.unsplash.com/photo-1556905055-8f358a7a47b2?w=600&auto=format&fit=crop&q=80",
                "Soft brushed fleece inside, ribbed cuffs and kangaroo front pocket with bold Puma Cat logo.",
                4.4, 5210, 85, true
            },
            {
                "Allen Solly Men's Classic Oxford Solid Formal Shirt - Sky Blue", "Fashion", "Allen Solly",
                1299.0, 2199.0,
                "https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=600&auto=format&fit=crop&q=80",
                "100% fine cotton breathable fabric, semi-cutaway collar, ideal for business meetings and casual Fridays.",
                4.3, 9840, 150, true
            },
            {
                "Nike Dri-FIT Men's Legend Short Sleeve Training T-Shirt", "Fashion", "Nike",
                1195.0, 1795.0,
                "https://images.unsplash.com/photo-1521572267360-ee0c2909d518?w=600&auto=format&fit=crop&q=80",
                "Sweat-wicking Dri-FIT technology keeps you dry and cool, standard fit for a relaxed, easy feel.",
                4.6, 6720, 120, true
            },
            {
                "U.S. Polo Assn. Men's Striped Regular Fit Pique Polo Shirt", "Fashion", "USPA",
                1499.0, 2499.0,
                "https://images.unsplash.com/photo-1625910513413-5b82098045d6?w=600&auto=format&fit=crop&q=80",
                "Signature embroidered player motif on chest, two-button placket, ribbed collar and sleeve bands.",
                4.4, 4390, 90, true
            },
            {
                "Woodland Men's Genuine Leather Biker Jacket - Vintage Brown", "Fashion", "Woodland",
                6999.0, 12999.0,
                "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=600&auto=format&fit=crop&q=80",
                "Heavy-duty full grain genuine leather, zippered pockets, quilted polyester lining for warmth.",
                4.7, 1840, 35, true
            },
            {
                "Van Heusen Men's Single Breasted Slim Fit Formal Blazer", "Fashion", "Van Heusen",
                4499.0, 7999.0,
                "https://images.unsplash.com/photo-1507679799987-c73779587ccf?w=600&auto=format&fit=crop&q=80",
                "Notched lapel collar, two-button closure, tailored fit crafted from premium wool-blend fabric.",
                4.5, 2340, 40, true
            },
            {
                "Fossil Grant Chronograph Blue Dial Men's Watch", "Fashion", "Fossil",
                9495.0, 13495.0,
                "https://images.unsplash.com/photo-1524805444758-089113d48a6d?w=600&auto=format&fit=crop&q=80",
                "44mm stainless steel case, rich brown genuine leather strap, roman numeral hour markers, 5 ATM water resistance.",
                4.7, 5410, 65, true
            },
            {
                "Ray-Ban Classic Aviator Sunglasses (Gold Frame, Green Lens)", "Fashion", "Ray-Ban",
                7490.0, 9890.0,
                "https://images.unsplash.com/photo-1511499767150-a48a237f0083?w=600&auto=format&fit=crop&q=80",
                "Iconic teardrop shape, 100% UV400 protection crystal glass lenses, sturdy metal frame with silicone nose pads.",
                4.8, 8740, 75, true
            },
            {
                "Tommy Hilfiger Men's Reversible Genuine Leather Belt", "Fashion", "Tommy Hilfiger",
                1999.0, 3499.0,
                "https://images.unsplash.com/photo-1624222247344-550fb60583dc?w=600&auto=format&fit=crop&q=80",
                "Two-in-one reversible twist buckle (Black on one side, Dark Brown on the other) with embossed logo.",
                4.6, 3890, 105, true
            },

            // === 5. WOMEN'S FASHION (10 products) ===
            {
                "Biba Women's Cotton Printed Anarkali Kurta with Dupatta Set", "Fashion", "Biba",
                2999.0, 5999.0,
                "https://images.unsplash.com/photo-1610030469983-98e550d6193c?w=600&auto=format&fit=crop&q=80",
                "Graceful ethnic floral print, flared hemline, matching pure cotton dupatta with gota patti border.",
                4.6, 4890, 80, true
            },
            {
                "Manyavar Mohey Art Silk Woven Banarasi Saree - Ruby Red", "Fashion", "Manyavar",
                3999.0, 7999.0,
                "https://images.unsplash.com/photo-1617627143750-d86bc21e42bb?w=600&auto=format&fit=crop&q=80",
                "Rich zari woven pallu and floral jaal work, comes with an unstitched matching blouse piece.",
                4.7, 3450, 60, true
            },
            {
                "Zara Floral Print Chiffon Maxi Dress - Emerald Multi", "Fashion", "Zara",
                3590.0, 4990.0,
                "https://images.unsplash.com/photo-1572804013309-59a88b7e92f1?w=600&auto=format&fit=crop&q=80",
                "V-neckline, long puffed sleeves, elasticated waist with flowy tiered skirt silhouette.",
                4.5, 2910, 45, true
            },
            {
                "Levi's Women's 721 High Rise Skinny Jeans - Medium Wash", "Fashion", "Levi's",
                2199.0, 3699.0,
                "https://images.unsplash.com/photo-1541099649105-f69ad21f3246?w=600&auto=format&fit=crop&q=80",
                "Figure-flattering high waist, innovative stretch fabric that hugs curves and holds shape.",
                4.6, 6120, 95, true
            },
            {
                "Michael Kors Jet Set Large Saffiano Leather Tote Bag - Luggage Brown", "Fashion", "Michael Kors",
                12999.0, 19999.0,
                "https://images.unsplash.com/photo-1584917865442-de89df76afd3?w=600&auto=format&fit=crop&q=80",
                "Scratch-resistant Saffiano leather, golden hardware, top zip closure with spacious interior pockets.",
                4.8, 1780, 25, true
            },
            {
                "H&M Women's Ribbed Knit Cardigan Sweater - Oatmeal Melange", "Fashion", "H&M",
                1499.0, 2299.0,
                "https://images.unsplash.com/photo-1434389677669-e08b4cac3105?w=600&auto=format&fit=crop&q=80",
                "Soft wool-blend knit, horn buttons, deep V-neck, drop shoulders and cozy relaxed fit.",
                4.4, 3840, 70, true
            },
            {
                "W for Woman Geometric Print Straight Kurta - Mustard", "Fashion", "W",
                1199.0, 1999.0,
                "https://images.unsplash.com/photo-1583391733956-3750e0ff4e8b?w=600&auto=format&fit=crop&q=80",
                "Mandarin collar with three-quarter sleeves, side slits, breathable viscose fabric ideal for daily wear.",
                4.3, 5620, 115, true
            },
            {
                "Titan Raga Viva Rose Gold Analog Watch with Crystal Accents", "Fashion", "Titan",
                4995.0, 6995.0,
                "https://images.unsplash.com/photo-1522335789203-aabd1fc54bc9?w=600&auto=format&fit=crop&q=80",
                "Elegantly crafted jewellery strap, sunray dial adorned with Swarovski crystals, 30m water resistant.",
                4.7, 4390, 85, true
            },
            {
                "Lavie Women's Betula Medium Faux Leather Handbag - Blush Pink", "Fashion", "Lavie",
                1699.0, 3990.0,
                "https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=600&auto=format&fit=crop&q=80",
                "Structured silhouette with twin grab handles, detachable shoulder strap, dual compartments.",
                4.3, 7820, 130, true
            },
            {
                "Forever New Pleated Halter Neck Cocktail Dress - Ruby", "Fashion", "Forever New",
                4299.0, 6800.0,
                "https://images.unsplash.com/photo-1515372039744-b8f02a3ae446?w=600&auto=format&fit=crop&q=80",
                "Accordion pleated woven georgette, high halter neckline with keyhole back, belted waist tie.",
                4.6, 1420, 30, true
            },

            // === 6. FOOTWEAR (10 products) ===
            {
                "Nike Air Jordan 1 Low Men's Basketball Sneakers - Chicago Red", "Footwear", "Nike",
                8995.0, 10295.0,
                "https://images.unsplash.com/photo-1552346154-21d32810aba3?w=600&auto=format&fit=crop&q=80",
                "Encapsulated Air-Sole unit provides lightweight cushioning, genuine leather upper offers durability and style.",
                4.9, 8950, 45, true
            },
            {
                "Adidas Ultraboost Light Running Shoes - Core Black", "Footwear", "Adidas",
                11999.0, 18999.0,
                "https://images.unsplash.com/photo-1584735935682-2f2b69dff9d2?w=600&auto=format&fit=crop&q=80",
                "Light BOOST midsole foam with 30% lighter material, Continental Rubber outsole for superior grip in wet/dry.",
                4.8, 6420, 60, true
            },
            {
                "Puma Smash v2 Leather Unisex Sneakers - White & Green", "Footwear", "Puma",
                2199.0, 3999.0,
                "https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=600&auto=format&fit=crop&q=80",
                "Tennis-inspired silhouette with clean leather upper, SoftFoam+ comfort sockliner for instant step-in comfort.",
                4.4, 15400, 180, true
            },
            {
                "Red Tape Men's Casual Walking Sneakers - Tan & Navy", "Footwear", "Red Tape",
                1499.0, 4999.0,
                "https://images.unsplash.com/photo-1560769629-975ec94e6a86?w=600&auto=format&fit=crop&q=80",
                "Memory foam insole, durable TPR sole, breathable perforated upper with lace-up closure.",
                4.3, 21300, 240, true
            },
            {
                "Woodland Men's Camel Suede High-Top Trekking Boots", "Footwear", "Woodland",
                3795.0, 5495.0,
                "https://images.unsplash.com/photo-1520639888713-7851133b1ed0?w=600&auto=format&fit=crop&q=80",
                "Genuine nubuck leather, grooved rubber traction outsole designed to grip rugged terrains and hills.",
                4.6, 9210, 90, true
            },
            {
                "Crocs Classic Clogs Unisex - Slate Grey", "Footwear", "Crocs",
                2495.0, 2995.0,
                "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?w=600&auto=format&fit=crop&q=80",
                "Water-friendly, lightweight Croslite foam construction with ventilation ports that add breathability.",
                4.7, 34200, 350, true
            },
            {
                "Bata Men's Formal Derbys Genuine Leather Shoes - Black", "Footwear", "Bata",
                1699.0, 2499.0,
                "https://images.unsplash.com/photo-1614252235316-8c857d38b5f4?w=600&auto=format&fit=crop&q=80",
                "Lace-up formal shoes made with fine genuine leather, cushioned footbed, anti-skid PU outsole.",
                4.2, 11400, 160, true
            },
            {
                "Metro Women's Block Heel Ankle Strap Sandals - Nude", "Footwear", "Metro",
                1890.0, 2690.0,
                "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?w=600&auto=format&fit=crop&q=80",
                "Comfortable 2.5-inch block heel, buckle ankle closure, cushioned insole for festive & party occasions.",
                4.4, 3890, 85, true
            },
            {
                "ASICS Gel-Kayano 30 Men's Stability Running Shoes", "Footwear", "ASICS",
                12999.0, 15999.0,
                "https://images.unsplash.com/photo-1539185441755-769473a23570?w=600&auto=format&fit=crop&q=80",
                "4D GUIDANCE SYSTEM for adaptive stability, PureGEL cushioning technology for softer landings.",
                4.8, 2340, 35, true
            },
            {
                "Clarks Women's Pure Tone Leather Loafers - Metallic Rose", "Footwear", "Clarks",
                3999.0, 6999.0,
                "https://images.unsplash.com/photo-1562273138-f46be4ebdf33?w=600&auto=format&fit=crop&q=80",
                "Ultra-soft leather slip-on loafers with Clarks Cushion Plus technology for effortless comfort.",
                4.5, 1890, 40, true
            },

            // === 7. HOME & KITCHEN (10 products) ===
            {
                "Philips Digital Air Fryer HD9252/90 (4.1 Litre, Rapid Air Tech)", "Home", "Philips",
                6999.0, 11995.0,
                "https://images.unsplash.com/photo-1585515320310-259814833e62?w=600&auto=format&fit=crop&q=80",
                "Fry with up to 90% less fat, touch screen with 7 presets, keep warm function, dishwasher safe parts.",
                4.6, 14200, 75, true
            },
            {
                "Prestige Iris 750 Watt Mixer Grinder with 3 Stainless Steel Jars", "Home", "Prestige",
                2999.0, 6295.0,
                "https://images.unsplash.com/photo-1570222094114-d054a817e56b?w=600&auto=format&fit=crop&q=80",
                "Heavy-duty 750W motor, 3 stainless steel jars plus transparent juicer jar with blade for smoothies.",
                4.3, 29800, 190, true
            },
            {
                "Dyson V12 Detect Slim Cordless Vacuum Cleaner", "Home", "Dyson",
                44900.0, 55900.0,
                "https://images.unsplash.com/photo-1558317374-067fb5f30001?w=600&auto=format&fit=crop&q=80",
                "Laser reveals microscopic dust, Piezo sensor automatically adapts suction, up to 60 mins run time.",
                4.8, 1650, 20, true
            },
            {
                "Wonderchef Granite Non-Stick Cookware Set (3 Pieces - Pan, Kadhai, Dosa Tawa)", "Home", "Wonderchef",
                2499.0, 4500.0,
                "https://images.unsplash.com/photo-1584269600464-37b1b58a9fe7?w=600&auto=format&fit=crop&q=80",
                "Virgin aluminum body with 5-layer granite PTFE coating, PFOA-free, induction and gas stove compatible.",
                4.4, 8740, 110, true
            },
            {
                "Kent Grand RO Water Purifier (8L Tank, UV+UF+TDS Control)", "Home", "Kent",
                13499.0, 19500.0,
                "https://images.unsplash.com/photo-1548839140-29a749e1bc4e?w=600&auto=format&fit=crop&q=80",
                "Multi-stage purification makes water 100% pure, TDS control retains essential natural minerals.",
                4.5, 11900, 65, true
            },
            {
                "Solimo 100% Cotton King Size Double Bedsheet with 2 Pillow Covers", "Home", "Solimo",
                799.0, 1500.0,
                "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=600&auto=format&fit=crop&q=80",
                "144 Thread Count soft cotton fabric, geometric royal blue print, fade resistant colors.",
                4.3, 23400, 210, true
            },
            {
                "Milton Thermosteel Flip Lid Insulated Flask Bottle (1000ml)", "Home", "Milton",
                899.0, 1150.0,
                "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=600&auto=format&fit=crop&q=80",
                "Double wall vacuum insulation keeps beverages hot or cold for 24 hours, food grade 304 stainless steel.",
                4.6, 38400, 320, true
            },
            {
                "SleepyCat Original 3-Layered Orthopedic Memory Foam Mattress (Queen)", "Home", "SleepyCat",
                10999.0, 15999.0,
                "https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?w=600&auto=format&fit=crop&q=80",
                "Gel memory foam keeps you cool, high-density base foam provides spine alignment, bamboo fiber cover.",
                4.7, 4520, 40, true
            },
            {
                "Pigeon by Stovekraft Special Cast Aluminum Non-Stick Flat Tawa (280mm)", "Home", "Pigeon",
                549.0, 1195.0,
                "https://images.unsplash.com/photo-1590794056226-79ef3a8147e1?w=600&auto=format&fit=crop&q=80",
                "Thick 4mm aluminum construction for even heat distribution, triple layer Greblon non-stick coating.",
                4.2, 42100, 290, true
            },
            {
                "Wipro Garnet 12W Smart LED Bulb with 16 Million Colors (WiFi)", "Home", "Wipro",
                599.0, 1290.0,
                "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=600&auto=format&fit=crop&q=80",
                "Control from anywhere via Wipro Next Smart Home App, voice control with Alexa and Google Assistant.",
                4.4, 18900, 260, true
            },

            // === 8. MAJOR APPLIANCES (10 products) ===
            {
                "LG 55-inch OLED evo 4K Ultra HD Smart TV (Dolby Vision & Atmos)", "Appliances", "LG",
                114990.0, 169990.0,
                "https://images.unsplash.com/photo-1593359677879-a4bb92f829d1?w=600&auto=format&fit=crop&q=80",
                "Self-lit OLED pixels for infinite contrast, α9 AI Processor 4K Gen6, 120Hz refresh rate with G-Sync.",
                4.8, 1420, 18, true
            },
            {
                "Samsung 253L 3-Star Inverter Double Door Refrigerator - Elegant Inox", "Appliances", "Samsung",
                25990.0, 31990.0,
                "https://images.unsplash.com/photo-1571175443880-49e1d25b2bc5?w=600&auto=format&fit=crop&q=80",
                "Digital Inverter Compressor with 20-year warranty, All-around cooling, MoistFresh Zone, toughened glass.",
                4.6, 9420, 45, true
            },
            {
                "IFB 8 Kg 5-Star AI Powered Front Load Washing Machine", "Appliances", "IFB",
                34990.0, 43990.0,
                "https://images.unsplash.com/photo-1626806787461-102c1bfaaea1?w=600&auto=format&fit=crop&q=80",
                "AI detects fabric weight and type to optimize wash duration, 2X Steam cycle, Aqua Energie filter.",
                4.5, 6120, 32, true
            },
            {
                "Daikin 1.5 Ton 5-Star Inverter Split AC (Copper Condenser)", "Appliances", "Daikin",
                44990.0, 58400.0,
                "https://images.unsplash.com/photo-1614633833026-0620866046e7?w=600&auto=format&fit=crop&q=80",
                "Triple Display, PM 2.5 filter, Coanda airflow for uniform cooling, Dew Clean technology.",
                4.7, 4890, 25, true
            },
            {
                "Whirlpool 20 Litre Solo Microwave Oven (Auto Cook Menus)", "Appliances", "Whirlpool",
                5890.0, 7890.0,
                "https://images.unsplash.com/photo-1574269909862-7e1d70bb8078?w=600&auto=format&fit=crop&q=80",
                "Press-type door opening, 5 power levels, defrost function, feather touch membrane control panel.",
                4.3, 12800, 80, true
            },
            {
                "Sony Bravia 65-inch 4K Ultra HD Smart LED Google TV", "Appliances", "Sony",
                74990.0, 99900.0,
                "https://images.unsplash.com/photo-1509281373149-e957c6296406?w=600&auto=format&fit=crop&q=80",
                "4K HDR Processor X1, Triluminos Pro display, Google TV with voice search, Motionflow XR 200.",
                4.7, 3950, 22, true
            },
            {
                "Bosch 13 Place Settings Free-Standing Dishwasher - Silver Inox", "Appliances", "Bosch",
                42990.0, 52990.0,
                "https://images.unsplash.com/photo-1581578731548-c64695cc6952?w=600&auto=format&fit=crop&q=80",
                "Intensive Kadhai programme cleans oily Indian utensils, EcoSilence Drive motor, DosageAssist.",
                4.8, 2740, 15, true
            },
            {
                "Bajaj New Shakti Neo 15 Litre Vertical Storage Water Heater Geyser", "Appliances", "Bajaj",
                5799.0, 9650.0,
                "https://images.unsplash.com/photo-1585338107529-13afc5f02586?w=600&auto=format&fit=crop&q=80",
                "Titanium Armour Technology prevents corrosion, swirl flow tech ensures 20% more hot water, 8 bar pressure.",
                4.3, 16400, 100, true
            },
            {
                "Havells Stealth Air 1200mm BLDC Ceiling Fan with Remote", "Appliances", "Havells",
                4999.0, 7890.0,
                "https://images.unsplash.com/photo-1615874959474-d609969a20ed?w=600&auto=format&fit=crop&q=80",
                "Super-efficient BLDC motor saves up to 60% electricity, aerodynamic quiet blades, RF remote control.",
                4.5, 7890, 85, true
            },
            {
                "Prestige 2000W Induction Cooktop with Indian Menu Presets", "Appliances", "Prestige",
                2699.0, 4195.0,
                "https://images.unsplash.com/photo-1544816155-12df9643f363?w=600&auto=format&fit=crop&q=80",
                "Dual heat sensor, feather touch buttons, automatic voltage regulator, aerodynamic cooling system.",
                4.4, 21900, 140, true
            },

            // === 9. GROCERY & GOURMET (10 products) ===
            {
                "Happilo Premium California Roasted & Salted Almonds (500g)", "Grocery", "Happilo",
                499.0, 895.0,
                "https://images.unsplash.com/photo-1508061252224-43375563916a?w=600&auto=format&fit=crop&q=80",
                "Handpicked 100% natural almonds, high in protein and fiber, gluten-free healthy snacking choice.",
                4.6, 28900, 300, true
            },
            {
                "Nescafé Gold Blend Freeze Dried Instant Coffee (100g Glass Jar)", "Grocery", "Nescafé",
                475.0, 550.0,
                "https://images.unsplash.com/photo-1514432324607-a09d9b4aefdd?w=600&auto=format&fit=crop&q=80",
                "Crafted with Mountain Grown Arabica beans, roasted to golden perfection for a smooth rich taste.",
                4.7, 19400, 240, true
            },
            {
                "Tata Tea Gold Premium Black Tea with Gently Rolled Long Leaves (1kg)", "Grocery", "Tata",
                520.0, 640.0,
                "https://images.unsplash.com/photo-1576092768241-dec231879fc3?w=600&auto=format&fit=crop&q=80",
                "Rich CTC tea mixed with 15% gently rolled long leaves to release delightful aroma upon brewing.",
                4.6, 42100, 400, true
            },
            {
                "Daawat Rozana Super Basmati Rice (5kg Bag)", "Grocery", "Daawat",
                399.0, 550.0,
                "https://images.unsplash.com/photo-1586201375761-83865001e31c?w=600&auto=format&fit=crop&q=80",
                "Slender grains aged to perfection, non-sticky texture, irresistible rich aroma for daily meals.",
                4.4, 31200, 260, true
            },
            {
                "Borges Extra Virgin Olive Oil Cold Pressed (1 Litre Bottle)", "Grocery", "Borges",
                899.0, 1499.0,
                "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=600&auto=format&fit=crop&q=80",
                "Made from the finest selected olives in Spain, rich in antioxidants, ideal for salad dressings and cooking.",
                4.7, 14800, 180, true
            },
            {
                "Cadbury Dairy Milk Silk Chocolate Family Pack (Pack of 4 x 150g)", "Grocery", "Cadbury",
                580.0, 720.0,
                "https://images.unsplash.com/photo-1549007994-cb92caebd54b?w=600&auto=format&fit=crop&q=80",
                "Creamier, smoother and silkier milk chocolate experience that melts in your mouth delightfully.",
                4.8, 54200, 500, true
            },
            {
                "Kellogg's Muesli with 21% Fruit Magic & Nuts (750g)", "Grocery", "Kellogg's",
                385.0, 480.0,
                "https://images.unsplash.com/photo-1517093157656-b9ec81615c1e?w=600&auto=format&fit=crop&q=80",
                "Power of 5 nutritious multigrains (Oats, Wheat, Corn, Rice, Barley) loaded with raisins, almonds, candied fruits.",
                4.5, 23900, 210, true
            },
            {
                "Fortune Sunlite Refined Sunflower Oil (5 Litre Can)", "Grocery", "Fortune",
                670.0, 850.0,
                "https://images.unsplash.com/photo-1620706857370-e1b9770e8bb1?w=600&auto=format&fit=crop&q=80",
                "Fortified with vitamins A and D, light and easy to digest, high smoking point suitable for frying.",
                4.4, 38900, 310, true
            },
            {
                "Nutella Hazelnut Cocoa Spread Jar (750g)", "Grocery", "Nutella",
                680.0, 850.0,
                "https://images.unsplash.com/photo-1589301760014-d929f3979dbc?w=600&auto=format&fit=crop&q=80",
                "Iconic spread made from selected roasted hazelnuts and skimmed milk with a hint of cocoa.",
                4.8, 41200, 350, true
            },
            {
                "Dabur Pure Honey Squeezy Bottle (1kg - Buy 1 Get 1 Free Promo)", "Grocery", "Dabur",
                399.0, 599.0,
                "https://images.unsplash.com/photo-1587049352846-4a222e784d38?w=600&auto=format&fit=crop&q=80",
                "100% pure NMR tested honey, no sugar adulteration, helps maintain immunity and supports weight management.",
                4.5, 27600, 280, true
            },

            // === 10. BEAUTY & PERSONAL CARE (10 products) ===
            {
                "Philips BT3231/15 Smart Beard Trimmer (Corded & Cordless)", "Beauty", "Philips",
                1499.0, 2295.0,
                "https://images.unsplash.com/photo-1621607512214-68297480165e?w=600&auto=format&fit=crop&q=80",
                "Lift & Trim system cuts 30% faster, 20 lock-in length settings, 60 minutes cordless use with USB charge.",
                4.5, 38900, 210, true
            },
            {
                "The Derma Co 10% Vitamin C Face Serum for Radiance & Glow (30ml)", "Beauty", "The Derma Co",
                549.0, 649.0,
                "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?w=600&auto=format&fit=crop&q=80",
                "Formulated with 5% Niacinamide and Hyaluronic Acid, fades dark spots and evens skin tone safely.",
                4.4, 21400, 180, true
            },
            {
                "Titan Skinn Raw Eau De Parfum for Men (100ml)", "Beauty", "Titan",
                2195.0, 2695.0,
                "https://images.unsplash.com/photo-1523293182086-7651a899d37f?w=600&auto=format&fit=crop&q=80",
                "Crisp citrus top notes with patchouli and violet heart leaves, refined long lasting woody fragrance.",
                4.6, 9420, 95, true
            },
            {
                "Forest Essentials Ayurvedic Soundarya Radiance Face Cream with 24K Gold (50g)", "Beauty", "Forest Essentials",
                3250.0, 3950.0,
                "https://images.unsplash.com/photo-1598440947619-2c35fc9aa908?w=600&auto=format&fit=crop&q=80",
                "Infused with pure 24 Karat Gold Bhasma, saffron and pure cow's ghee to restore skin elasticity.",
                4.7, 3120, 40, true
            },
            {
                "Dyson Supersonic Hair Dryer (Iron/Fuchsia with 5 Styling Attachments)", "Beauty", "Dyson",
                34900.0, 39900.0,
                "https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?w=600&auto=format&fit=crop&q=80",
                "Intelligent heat control prevents extreme heat damage, powerful digital motor V9 for fast drying.",
                4.8, 2890, 30, true
            },
            {
                "L'Oréal Paris Hyaluronic Acid Revitalift Hydrating Shampoo & Conditioner Combo", "Beauty", "L'Oreal",
                799.0, 1198.0,
                "https://images.unsplash.com/photo-1535585209827-a15fcdbc4c2d?w=600&auto=format&fit=crop&q=80",
                "Formulated with skincare hero Hyaluronic Acid, provides 72 hours of intense hydration to dry hair.",
                4.3, 14200, 150, true
            },
            {
                "Neutrogena Ultra Sheer Dry-Touch Sunscreen Broad Spectrum SPF 50+ (88ml)", "Beauty", "Neutrogena",
                520.0, 675.0,
                "https://images.unsplash.com/photo-1556228720-195a672e8a03?w=600&auto=format&fit=crop&q=80",
                "Helioplex technology protects against harmful UVA/UVB rays, lightweight, non-comedogenic matte finish.",
                4.6, 31200, 290, true
            },
            {
                "Maybelline New York Super Stay Matte Ink Liquid Lipstick - Pioneer Red", "Beauty", "Maybelline",
                449.0, 699.0,
                "https://images.unsplash.com/photo-1586495777744-4413f21062fa?w=600&auto=format&fit=crop&q=80",
                "Up to 16-hour long-lasting wear, intensely pigmented matte finish, arrow applicator for precise lines.",
                4.5, 48900, 420, true
            },
            {
                "Nivea Men Deep Impact Fresh Shower Gel & Body Wash (500ml)", "Beauty", "Nivea",
                299.0, 450.0,
                "https://images.unsplash.com/photo-1608248597359-052441c0989f?w=600&auto=format&fit=crop&q=80",
                "Infused with natural microfine clay that absorbs impurities, long-lasting cedarwood freshness.",
                4.4, 18900, 200, true
            },
            {
                "Oral-B Pro 3 Electric Rechargeable Toothbrush with 360 Gum Pressure Sensor", "Beauty", "Oral-B",
                3499.0, 5999.0,
                "https://images.unsplash.com/photo-1559591937-e108151e29e9?w=600&auto=format&fit=crop&q=80",
                "Removes 100% more plaque than a standard manual toothbrush, 3 brushing modes with 2-minute timer.",
                4.7, 7840, 75, true
            },

            // === 11. SPORTS & FITNESS (10 products) ===
            {
                "Boldfit Heavy Duty PVC 20kg Adjustable Dumbbells Set with Rods", "Sports", "Boldfit",
                1299.0, 2999.0,
                "https://images.unsplash.com/photo-1584735935682-2f2b69dff9d2?w=600&auto=format&fit=crop&q=80",
                "Complete home gym kit with anti-slip weight plates, connector rod to transform into barbell.",
                4.3, 19400, 160, true
            },
            {
                "Yonex Astrox 77 Play Graphite Badminton Racket (Strung)", "Sports", "Yonex",
                2499.0, 4290.0,
                "https://images.unsplash.com/photo-1626224583764-f87db24ac4ea?w=600&auto=format&fit=crop&q=80",
                "Rotational Generator System, Rotational power frame for steep attacks and fast-paced rallies.",
                4.6, 8420, 85, true
            },
            {
                "Nivia Storm Football Rubber Moulded (Size 5)", "Sports", "Nivia",
                449.0, 680.0,
                "https://images.unsplash.com/photo-1579952363873-27f3bade9f55?w=600&auto=format&fit=crop&q=80",
                "High resistance rubber outer layer, suitable for hard ground and wet turf, 32-panel design.",
                4.4, 26900, 310, true
            },
            {
                "Boldfit Anti-Skid Yoga Mat 10mm Extra Thick with Carrying Strap", "Sports", "Boldfit",
                799.0, 1999.0,
                "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=600&auto=format&fit=crop&q=80",
                "High density NBR foam cushions spine, hips, knees and elbows on hard floors, waterproof surface.",
                4.5, 34200, 280, true
            },
            {
                "Decathlon Domyos Resistance Band Set (3-Pack - Light, Medium, Heavy)", "Sports", "Decathlon",
                599.0, 999.0,
                "https://images.unsplash.com/photo-1598289431512-b97b0917affc?w=600&auto=format&fit=crop&q=80",
                "100% natural latex elastic bands for strength training, physical therapy, and glute activation workouts.",
                4.6, 12800, 190, true
            },
            {
                "Cosco Light Cricket Tennis Ball (Heavy Weight, Pack of 6)", "Sports", "Cosco",
                420.0, 540.0,
                "https://images.unsplash.com/photo-1531415074868-036b1c57e329?w=600&auto=format&fit=crop&q=80",
                "Standard high bounce tennis balls for outdoor street and turf cricket matches, durable felt cover.",
                4.5, 18900, 350, true
            },
            {
                "Strauss Adjustable Hand Grip Strengthener (10kg - 40kg)", "Sports", "Strauss",
                249.0, 499.0,
                "https://images.unsplash.com/photo-1517838277536-f5f99be501cd?w=600&auto=format&fit=crop&q=80",
                "Ergonomic rubberized grip with adjustable resistance dial to build forearm and wrist strength.",
                4.4, 15400, 220, true
            },
            {
                "Firefox Bikes Grunge-D 26T 21-Speed Mountain Bicycle", "Sports", "Firefox",
                14999.0, 19500.0,
                "https://images.unsplash.com/photo-1485965120184-e220f721d03e?w=600&auto=format&fit=crop&q=80",
                "Alloy hardtail frame with front suspension fork, Shimano 21-speed shifters, mechanical disc brakes.",
                4.7, 1850, 20, true
            },
            {
                "Speedo Fastskin Elite Swimming Goggles (UV Protection & Anti-Fog)", "Sports", "Speedo",
                1899.0, 2499.0,
                "https://images.unsplash.com/photo-1530549387789-4c1017266635?w=600&auto=format&fit=crop&q=80",
                "Hydrodynamic profile minimizes drag in water, soft silicone seals for leak-proof comfort.",
                4.6, 3420, 60, true
            },
            {
                "SG Savage Edition English Willow Cricket Bat (Full Size SH)", "Sports", "SG",
                8999.0, 12999.0,
                "https://images.unsplash.com/photo-1540747913346-19e32dc3e97e?w=600&auto=format&fit=crop&q=80",
                "Handcrafted from Grade 2 English Willow, massive thick edges, curved blade for powerful shot making.",
                4.8, 1450, 25, true
            },

            // === 12. BOOKS & STATIONERY (10 products) ===
            {
                "Atomic Habits by James Clear (Hardcover International Bestseller)", "Books", "Penguin",
                540.0, 799.0,
                "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=600&auto=format&fit=crop&q=80",
                "An Easy & Proven Way to Build Good Habits & Break Bad Ones. Over 15 million copies sold globally.",
                4.9, 64200, 400, true
            },
            {
                "The Psychology of Money by Morgan Housel", "Books", "Jaico",
                299.0, 450.0,
                "https://images.unsplash.com/photo-1592496431122-2349e0fbc666?w=600&auto=format&fit=crop&q=80",
                "Timeless lessons on wealth, greed, and happiness. Essential personal finance and investing principles.",
                4.8, 48900, 350, true
            },
            {
                "Clean Code: A Handbook of Agile Software Craftsmanship by Robert C. Martin", "Books", "Pearson",
                899.0, 1299.0,
                "https://images.unsplash.com/photo-1532012164546-f432f2e37b73?w=600&auto=format&fit=crop&q=80",
                "The definitive programming book on writing meaningful names, clean functions, error handling, and unit tests.",
                4.9, 14200, 95, true
            },
            {
                "Ikigai: The Japanese Secret to a Long and Happy Life", "Books", "Penguin",
                349.0, 550.0,
                "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=600&auto=format&fit=crop&q=80",
                "Discover your purpose and live a purposeful, mindful life inspired by the centenary elders of Okinawa.",
                4.7, 39500, 310, true
            },
            {
                "Rich Dad Poor Dad by Robert T. Kiyosaki", "Books", "Plata",
                320.0, 499.0,
                "https://images.unsplash.com/photo-1543002588-bfa74002ed7e?w=600&auto=format&fit=crop&q=80",
                "What the rich teach their kids about money that the poor and middle class do not! All-time classic.",
                4.7, 52100, 380, true
            },
            {
                "Classmate Pulse Spiral Bound Notebook (Pack of 6, Single Line, 300 Pages)", "Books", "Classmate",
                480.0, 600.0,
                "https://images.unsplash.com/photo-1589829085413-56de8ae18c73?w=600&auto=format&fit=crop&q=80",
                "High quality elemental chlorine-free paper, micro-perforated sheets, sturdy poly-cover binding.",
                4.6, 21900, 250, true
            },
            {
                "Parker Sonnet Black Lacquer Gold Trim Rollerball Pen in Gift Box", "Books", "Parker",
                2499.0, 3499.0,
                "https://images.unsplash.com/photo-1583485088034-697b5bc54ccd?w=600&auto=format&fit=crop&q=80",
                "Iconic arrow clip with 23K gold plated finish, delivers effortlessly smooth ink flow on any paper.",
                4.7, 4890, 80, true
            },
            {
                "Faber-Castell Connector Pen Set (50 Assorted Sketch Pen Shades)", "Books", "Faber-Castell",
                399.0, 500.0,
                "https://images.unsplash.com/photo-1513542789411-b6a5d4f31634?w=600&auto=format&fit=crop&q=80",
                "Vibrant washable water-based ink, caps click together for building and creating shapes, non-toxic.",
                4.5, 17800, 200, true
            },
            {
                "Casio FX-991CW ClassWiz Non-Programmable Scientific Calculator (540 Functions)", "Books", "Casio",
                1495.0, 1695.0,
                "https://images.unsplash.com/photo-1594980596870-8aa52a78d8cd?w=600&auto=format&fit=crop&q=80",
                "High definition 4-gradation natural textbook display, recommended for engineering & science students.",
                4.8, 31200, 180, true
            },
            {
                "Sapiens: A Brief History of Humankind by Yuval Noah Harari", "Books", "Vintage",
                450.0, 699.0,
                "https://images.unsplash.com/photo-1497633762265-9d179a990aa6?w=600&auto=format&fit=crop&q=80",
                "Groundbreaking narrative of how an insignificant ape became the ruler of planet Earth.",
                4.8, 41900, 320, true
            }
        };
    }
}
