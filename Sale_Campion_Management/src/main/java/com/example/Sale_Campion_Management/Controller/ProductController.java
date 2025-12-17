package com.example.Sale_Campion_Management.Controller;
import com.example.Sale_Campion_Management.Model.Product;
import com.example.Sale_Campion_Management.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.Sale_Campion_Management.Dto.PagesResponceDto;

import java.util.List;

@RestController
@RequestMapping("/Product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    public List<Product> addallproduct (@RequestBody List<Product> product){
        return productService.addallproduct(product);
    }
    @Autowired
    private ProductService service;

    @GetMapping
    public PagesResponceDto getProducts(
            @RequestParam int page,
            @RequestParam int pageSize
    ){
        return service.getPaginatedProducts(page, pageSize);
    }

}
