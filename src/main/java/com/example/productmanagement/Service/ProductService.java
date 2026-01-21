package com.example.productmanagement.Service;

import com.example.productmanagement.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    List<Product> products =new ArrayList<>();
    public ProductService(){
    Product product= new Product(1,"Laptop Dell", 2000.0);
    Product product1= new Product(2,"iphone 15", 3000.0);
    Product product2= new Product(3,"Chuột Logitech", 35.0);
this.products.add(product);
this.products.add(product1);
this.products.add(product2);

    }
public List<Product> getAllProducts(){
        return this.products;

}}
