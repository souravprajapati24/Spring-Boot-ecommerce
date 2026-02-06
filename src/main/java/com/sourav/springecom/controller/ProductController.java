package com.sourav.springecom.controller;

import com.sourav.springecom.model.Product;
import com.sourav.springecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")  // api url mapping on controller level
@CrossOrigin("http://localhost:5173/")
public class ProductController {

    @Autowired
   private ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

//    @PostMapping("/load")
//    public String loadDummyData(){
//        service.load();
//        return "loaded";
//    }

    @GetMapping("/product/{pId}")
    public ResponseEntity<Product> getProductById(@PathVariable int pId){
        Product product = productService.getProductById(pId);

        if(product!=null){
            return new ResponseEntity<>(product,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){  // question mark is for returning any type
        Product savedProduct = null; // @RequestPart is for getting posted data from the request body in parts (here we are taking json data and imagefile seperately)
        try {
            savedProduct = productService.addProduct(product , imageFile);
            return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage() , HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/product/{productId}/image")  // displaying the image or fetching the image data 0r displaying the image on the ui
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId){
        if(productService.getProductById(productId)!=null){
            return new ResponseEntity<>(productService.getProductById(productId).getImageData(),HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/product/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable int productId){
        if(productService.getProductById(productId)!=null){
            productService.deleteProduct(productId);
            return new ResponseEntity<>("Deleted" , HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/product/{productId}")
    public ResponseEntity<String> updateProduct(@PathVariable int productId ,@RequestPart Product product,@RequestPart MultipartFile imageFile){
        Product updatedProduct = null;
        try{
            updatedProduct = productService.updateProduct(product,imageFile);
            return new ResponseEntity<>("Updated", HttpStatus.OK);
        }
        catch (IOException e){
            return new ResponseEntity<>(e.getMessage() , HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/products/search")  // controller accepting the parameter from the ulr query from the frontend
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
        List<Product> products = productService.searchKeyword(keyword);
        System.out.println("Searching with "+keyword);
        return new ResponseEntity<>(products,HttpStatus.OK);
    }




}
