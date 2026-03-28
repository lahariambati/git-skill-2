package com.inventory;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert
        Product p = new Product(1,"Laptop","Gaming Laptop",70000,5);
        //dao.saveProduct(p);

        // Read
        Product result = dao.getProduct(2);
        if(result != null) {
            System.out.println(result.getName()+" "+result.getPrice());
        }

        // Update
        //dao.updateProduct(1,65000,10);

        // Delete
        dao.deleteProduct(1);
    }
}