package com.spring.webApp.controller;

import com.spring.webApp.model.Product;
import com.spring.webApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
@RestController
public class ProductController {
    @Autowired
    ProductService productService;

    @GetMapping("/products")
    public List<Product> getProducts(){
        return productService.getAllProducts();
    }
    @GetMapping("/product/{Id}")
    public Product getProductById(@PathVariable int Id){
        return productService.getProductById(Id);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product prod){
        productService.addProduct(prod);
    }

    @PutMapping("/products")
    public Product updateProduct(@RequestBody Product prod){
        return productService.updateProduct(prod);
    }
    @DeleteMapping("/product/{Id}")
    public void deleteProductbyId(@PathVariable int Id){
         productService.deleteProductById(Id);

    }
}
