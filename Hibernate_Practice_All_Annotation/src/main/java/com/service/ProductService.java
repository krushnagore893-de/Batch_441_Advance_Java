
package com.service;

import java.util.List;

import com.dao.ProductDao;
import com.entity.Product;

public class ProductService {

    ProductDao dao = new ProductDao();

    // insertdata
    public void insertProductData(Product p) {

        dao.insertProductData(p);

    }

    // getdata
    public Product getProductData(int id) {

        return dao.getProductData(id);

    }

    // updatedata
    public void updateProductData(Product p) {

        dao.updateProductData(p);

    }

    // deletedata
    public void deleteProductData(int id) {

        dao.deleteProductData(id);

    }
}
