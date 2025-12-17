package com.example.Sale_Campion_Management.Dto;

import com.example.Sale_Campion_Management.Model.Product;
import jdk.jfr.DataAmount;

import java.util.List;

public class PagesResponceDto {
    private List<Product> products;
    private int page;
    private int pageSize;
    private int totalPages;

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public void setData(List<Product> content) {
    }
}
