
package com.controller;

import java.util.List;

import com.entity.Product;
import com.service.ProductService;

public class ProductController {

    ProductService service = new ProductService();

    // insert data
    public void insertProductData(Product p) {

        service.insertProductData(p);

        System.out.println("Product Inserted Successfully!");
    }

    // GET data
    public Product getProductData(int id) {

        return service.getProductData(id);
    }

    

    // update data
    public void updateProductData(Product p) {

        service.updateProductData(p);

        System.out.println("Product Updated Successfully!");
    }

    // delete data
    public void deleteProductData(int id) {

        service.deleteProductData(id);

        System.out.println("Product Deleted Successfully!");
    }
}
