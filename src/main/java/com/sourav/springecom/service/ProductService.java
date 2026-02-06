package com.sourav.springecom.service;

import com.sourav.springecom.model.Product;
import com.sourav.springecom.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;
    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product getProductById(int pId){
        return repo.findById(pId).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());  // all these operations are for saving the details of the image
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());
        return repo.save(product); // it will return the saved product
    }

    public void deleteProduct(int productId){
        repo.deleteById(productId);
    }

    public Product updateProduct(Product product , MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());

        return repo.save(product);
    }

    public List<Product> searchKeyword(String keyword) {
        return repo.searchProducts(keyword);
    }

//    public void load(){
//        List<Product> products = List.of(
//
//                new Product(
//                        1,
//                        "iPhone 15",
//                        "Latest Apple smartphone with A17 chip",
//                        "Apple",
//                        new BigDecimal("79999"),
//                        "Smartphone",
//                        new Date(),
//                        true,
//                        50
//                ),
//
//                new Product(
//                        2,
//                        "Galaxy S24",
//                        "Flagship Samsung phone with AMOLED display",
//                        "Samsung",
//                        new BigDecimal("74999"),
//                        "Smartphone",
//                        new Date(),
//                        true,
//                        40
//                ),
//
//                new Product(
//                        3,
//                        "MacBook Air M2",
//                        "Lightweight laptop with Apple M2 chip",
//                        "Apple",
//                        new BigDecimal("114999"),
//                        "Laptop",
//                        new Date(),
//                        true,
//                        25
//                ),
//
//                new Product(
//                        4,
//                        "Sony WH-1000XM5",
//                        "Noise cancelling wireless headphones",
//                        "Sony",
//                        new BigDecimal("29999"),
//                        "Headphones",
//                        new Date(),
//                        true,
//                        60
//                ),
//
//                new Product(
//                        5,
//                        "Logitech MX Master 3",
//                        "Advanced wireless mouse for productivity",
//                        "Logitech",
//                        new BigDecimal("9999"),
//                        "Accessories",
//                        new Date(),
//                        false,
//                        0
//                )
//        );
//
//        repo.saveAll(products);
//
//    }
}
