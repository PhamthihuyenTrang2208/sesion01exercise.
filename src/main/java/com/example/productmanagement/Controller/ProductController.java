package com.example.productmanagement.Controller;

import com.example.productmanagement.Model.Product;
import com.example.productmanagement.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping("/api/v1/products")
    public ResponseEntity<?> findAll(){
        List<Product> products=productService.getAllProducts();
        return new ResponseEntity<>(productService, HttpStatus.OK);
    }
}
