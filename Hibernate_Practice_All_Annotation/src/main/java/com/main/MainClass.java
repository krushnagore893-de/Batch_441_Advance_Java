
package com.main;

import com.entity.Product;
import com.controller.ProductController;

public class MainClass {

    public static void main(String[] args) {

        ProductController controller = new ProductController();

        // 1. INSERT PRODUCT

        Product p = new Product(
                "Samsung Mobile",
                "PRO106",
                "Samsung Galaxy S24",
                "Samsung",
                "Electronics",
                75000,
                10,
                67500,
                1,
                100,
                "Black",
                "6.2 Inch",
                0.2,
                "Glass and Aluminium",
                "Samsung Electronics",
                "2026-01-15",
                "2029-01-15",
                2,
                "Active"
        );

        controller.insertProductData(p);


        // 2. GET PRODUCT BY ID
//
//        int id = 1; // Existing Product ID from database
//
//        Product product = controller.getProductData(id);
//
//        System.out.println("Product Details:");
//
//        if (product != null) {
//            System.out.println(product);
//        } else {
//            System.out.println("Product Not Found!");
//        }


        // 3. UPDATE PRODUCT

        /*
        Product p1 = controller.getProductData(id);

        if (p1 != null) {

            p1.setProductName("HP Laptop");
            p1.setBrand("HP");
            p1.setPrice(70000);

            controller.updateProductData(p1);
        }
        */


        // 4. DELETE PRODUCT

//        int id = 1; // Existing Product ID
//
//        Product product = controller.getProductData(id);
//
//        if (product != null) {
//
//            controller.deleteProductData(id);
//
//            System.out.println("Product Deleted Successfully!");
//
//        } else {
//
//            System.out.println("Product Not Found!");
//        }

    }
}
