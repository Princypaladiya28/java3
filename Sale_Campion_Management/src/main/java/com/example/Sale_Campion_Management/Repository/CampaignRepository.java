package com.example.Sale_Campion_Management.Repository;

import com.example.Sale_Campion_Management.Model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CampaignRepository extends JpaRepository<Campaign,Integer> {
    List<Campaign> findByEnddateLessThanEqual(LocalDate today);

}
