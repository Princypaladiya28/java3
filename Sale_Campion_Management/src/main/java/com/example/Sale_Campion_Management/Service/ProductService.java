package com.example.Sale_Campion_Management.Service;

import com.example.Sale_Campion_Management.Dto.PagesResponceDto;
import com.example.Sale_Campion_Management.Model.Product;
import com.example.Sale_Campion_Management.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

public List<Product> addallproduct(List<Product> product){
    for(Product p : product){
        int mrp= p.getMrp();
        int discount=p.getDiscount();
        int finalprice= mrp - (mrp*discount/100);
        p.setCurrent_price(finalprice);
    }
    return repo.saveAll(product);
    }
    public PagesResponceDto getPaginatedProducts(int page, int pageSize){
        Page<Product> productPage = repo.findAll(PageRequest.of(page - 1, pageSize));
        PagesResponceDto response = new PagesResponceDto();
        response.setProducts(productPage.getContent());
        response.setPage(page);
        response.setPageSize(pageSize);
        response.setTotalPages(productPage.getTotalPages());
        return response;
    }
}
