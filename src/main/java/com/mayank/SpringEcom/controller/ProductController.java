package com.mayank.SpringEcom.controller;

import com.mayank.SpringEcom.model.Product;
import com.mayank.SpringEcom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {
    @Autowired
    private ProductService ps;
    @GetMapping("/products")
    public ResponseEntity< List<Product>> products(){
        return new ResponseEntity<>(ps.getAllProducts() , HttpStatus.ACCEPTED);
    }
    @GetMapping("/product/{id}")
    public Optional<Product> getProductById(@PathVariable int id ){
        return ps.getProductById(id);
    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product , @RequestPart MultipartFile imageFile){
        Product product1 = null;
        try {
            product1 = ps.addProduct(product, imageFile);
            return new ResponseEntity<>( product1,HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("product/{productId}/image")
    public ResponseEntity<byte[]> getProductImage(@PathVariable int productId){
        Optional<Product> product = Optional.empty();
        try {
            product = ps.getProductImage(productId);
            return new ResponseEntity<>(product.get().getImageData(),HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id, @RequestPart Product product , @RequestPart MultipartFile imageFile){

        Product product1 = null;
        try {
            product1 = ps.addProduct(product, imageFile);
            return new ResponseEntity<>( product1,HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable int id){
        ps.deleteProduct(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchByProductId(@RequestParam String keyword){
        List<Product> products = ps.searchProduct(keyword);
        System.out.println("Search with " + keyword );
        return new ResponseEntity<>(products,HttpStatus.OK);
    }

}



