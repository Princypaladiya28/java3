package com.example.Sale_Campion_Management.Repository;

import com.example.Sale_Campion_Management.Model.PriceHistory;
import com.example.Sale_Campion_Management.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PriceHistoryRepository extends JpaRepository<PriceHistory,Integer> {
    List<PriceHistory>findByProduct(Product product);
}
