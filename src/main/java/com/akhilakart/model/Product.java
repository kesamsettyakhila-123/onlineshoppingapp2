package com.akhilakart.model;

import java.io.Serializable;

public class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String category;
    private String brand;
    private double price;
    private double originalPrice;
    private int discountPercent;
    private String imageUrl;
    private String description;
    private double rating;
    private int reviewsCount;
    private int stock;
    private boolean assured;

    public Product() {
    }

    public Product(int id, String name, String category, String brand, double price, double originalPrice,
                   String imageUrl, String description, double rating, int reviewsCount, int stock, boolean assured) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
        this.originalPrice = originalPrice;
        this.imageUrl = imageUrl;
        this.description = description;
        this.rating = rating;
        this.reviewsCount = reviewsCount;
        this.stock = stock;
        this.assured = assured;
        this.discountPercent = calculateDiscount();
    }

    public int calculateDiscount() {
        if (originalPrice > price && originalPrice > 0) {
            return (int) Math.round(((originalPrice - price) / originalPrice) * 100);
        }
        return 0;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        this.price = price;
        this.discountPercent = calculateDiscount();
    }

    public double getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(double originalPrice) {
        this.originalPrice = originalPrice;
        this.discountPercent = calculateDiscount();
    }

    public int getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(int discountPercent) { this.discountPercent = discountPercent; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getReviewsCount() { return reviewsCount; }
    public void setReviewsCount(int reviewsCount) { this.reviewsCount = reviewsCount; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public boolean isAssured() { return assured; }
    public void setAssured(boolean assured) { this.assured = assured; }
}
