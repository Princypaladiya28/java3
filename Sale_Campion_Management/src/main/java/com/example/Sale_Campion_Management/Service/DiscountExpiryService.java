package com.example.Sale_Campion_Management.Service;
import com.example.Sale_Campion_Management.Model.Campaign;
import com.example.Sale_Campion_Management.Model.CampaignDiscount;
import com.example.Sale_Campion_Management.Model.Product;
import com.example.Sale_Campion_Management.Repository.CampaignRepository;
import com.example.Sale_Campion_Management.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class DiscountExpiryService {

    @Autowired
    private CampaignRepository campaignRepo;

    @Autowired
    private ProductRepository productRepo;

    // Runs every day at 12:00 AM
    @Scheduled(cron = "0 0 12 * * *")
    public void expireOldCampaigns() {
        LocalDate today = LocalDate.now();
        List<Campaign> finishedCampaigns =
                campaignRepo.findByEnddateLessThanEqual(today);
        for (Campaign c : finishedCampaigns)
            System.out.println("Expired campaigns processed.");
    }
}

