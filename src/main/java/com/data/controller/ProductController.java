package com.data.controller;

import com.data.dto.ProductCreateRequest;
import com.data.dto.ProductUpdateRequest;
import com.data.entity.Product;
import com.data.repository.ProductRepository;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.DocFlavor;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductRepository productRepo;

    //Xem toàn bộ sản phẩm
    @Operation(summary = "Get all Products")
    @GetMapping("/products")
    public ResponseEntity<?> getAll() {
        List<Product> products = productRepo.findAll();

        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    //    Tạo mới Product
    @Operation(summary = "Create new product")
    @PostMapping("/products")
    public ResponseEntity<?> cteate(@RequestBody ProductCreateRequest request) {
        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setProductType(request.getProductType());

        productRepo.save(product);
        return new ResponseEntity<>("Create product successfully: " + request.getProductName(), HttpStatus.CREATED);
    }

    //    Cập nhật Product
    @Operation(summary = "Update product")
    @PutMapping("/products/{id}")
    public ResponseEntity<?> update(@PathVariable(value = "id") Integer id,
                                    @RequestBody ProductUpdateRequest request) {

        Optional<Product> opProduct = productRepo.findById(id);
        if (opProduct.isEmpty()) {
            return new ResponseEntity<>("Not found product, id = " + id, HttpStatus.BAD_REQUEST);
        }

        Product product = opProduct.get();
        product.setProductName(request.getProductName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setProductType(request.getProductType());

        productRepo.save(product);

        return new ResponseEntity<>("Update successfully: " + request.getProductName(), HttpStatus.OK);
    }

    //    Xoá Product
    @Operation(summary = "Delete product")
    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> delete(@PathVariable(value = "id") Integer id) {
        Optional<Product> opProduct = productRepo.findById(id);
        if (opProduct.isEmpty()) {
            return new ResponseEntity<>("Not found product, id = " + id, HttpStatus.BAD_REQUEST);
        }
        Product product = opProduct.get();
        productRepo.delete(product);

        return new ResponseEntity<>("Delete successfully, id = " + id, HttpStatus.OK);
    }

    //    Tìm kiếm Product theo product name
    @Operation(summary = "Search product by name")
    @GetMapping("/products/search-by-name")
    public ResponseEntity<?> searchName(@RequestParam(value = "keyword", required = false) String keyword) {
        if (keyword == null) {
            return new ResponseEntity<>("Product is required", HttpStatus.BAD_REQUEST);
        }

        List<Product> products = productRepo.getInfoProductByProductName(keyword);
        return ResponseEntity.ok(products);
    }

    //    Tìm kiếm Product theo Price
    @Operation(summary = "Search product by price")
    @GetMapping("/products/search-by-price")
    public ResponseEntity<?> searchPrice(@RequestParam(value = "minPrice", required = false) int minPrice,
                                         @RequestParam(value = "maxPrice", required = false) int maxPrice) {
        List<Product> products = productRepo.getInfoProductByPrice(minPrice, maxPrice);

        return ResponseEntity.ok(products);
    }

}
