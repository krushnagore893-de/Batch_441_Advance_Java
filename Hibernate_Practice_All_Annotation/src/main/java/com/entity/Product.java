
package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
@Table(name = "productInfo")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productId;

    @Column(nullable = false, length = 20)
    private String productName;

    @Column(unique = true, nullable = false, length = 20)
    private String productCode;

    @Column(length = 100)
    private String description;

    @Column(length = 20)
    private String brand;

    @Column(length = 20)
    private String category;

    @Column(nullable = false)
    private double price;

    private double discount;
    private double finalPrice;
    private int quantity;
    private int stock;

    @Column(length = 10)
    private String color;

    @Column(length = 20)
    private String size;

    private double weight;

    @Column(length = 50)
    private String material;

    @Column(length = 100)
    private String manufacturer;

    private String manufactureDate;
    private String expiryDate;
    private int warranty;

    @Column(length = 20)
    private String status;

    // Default Constructor
    public Product() {
        super();
    }

    // Parameterized Constructor
    public Product(String productName, String productCode,
            String description, String brand, String category,
            double price, double discount, double finalPrice,
            int quantity, int stock, String color, String size,
            double weight, String material, String manufacturer,
            String manufactureDate, String expiryDate,
            int warranty, String status) {

        this.productName = productName;
        this.productCode = productCode;
        this.description = description;
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.discount = discount;
        this.finalPrice = finalPrice;
        this.quantity = quantity;
        this.stock = stock;
        this.color = color;
        this.size = size;
        this.weight = weight;
        this.material = material;
        this.manufacturer = manufacturer;
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate;
        this.warranty = warranty;
        this.status = status;
    }

    // Getters and Setters
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getManufactureDate() {
        return manufactureDate;
    }

    public void setManufactureDate(String manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Product [productId=" + productId
                + ", productName=" + productName
                + ", productCode=" + productCode
                + ", description=" + description
                + ", brand=" + brand
                + ", category=" + category
                + ", price=" + price
                + ", discount=" + discount
                + ", finalPrice=" + finalPrice
                + ", quantity=" + quantity
                + ", stock=" + stock
                + ", color=" + color
                + ", size=" + size
                + ", weight=" + weight
                + ", material=" + material
                + ", manufacturer=" + manufacturer
                + ", manufactureDate=" + manufactureDate
                + ", expiryDate=" + expiryDate
                + ", warranty=" + warranty
                + ", status=" + status + "]";
    }
}
