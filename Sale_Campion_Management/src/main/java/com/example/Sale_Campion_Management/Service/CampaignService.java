package com.example.Sale_Campion_Management.Service;
import com.example.Sale_Campion_Management.Model.Campaign;
import com.example.Sale_Campion_Management.Model.CampaignDiscount;
import com.example.Sale_Campion_Management.Model.Product;
import com.example.Sale_Campion_Management.Repository.CampaignDiscountRepository;
import com.example.Sale_Campion_Management.Repository.CampaignRepository;
import com.example.Sale_Campion_Management.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CampaignService {
    @Autowired
    private PriceHistoryService priceHistoryService;

    @Autowired
    private CampaignRepository campaignRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CampaignDiscountRepository campaignDiscountRepository;

    public Campaign createcamaign(Campaign campaign) {

        Campaign savedCampaign = campaignRepository.save(campaign);

        LocalDate today = LocalDate.now();
        LocalDate start = campaign.getStartdate();
        LocalDate end = campaign.getEnddate();

        boolean isActive = !today.isBefore(start) && !today.isAfter(end);

        for (CampaignDiscount d : campaign.getCampaignDiscounts()) {
            d.setCampaign(savedCampaign);
            Product p = productRepository.findById(
                    d.getProduct().getProduct_id()
            ).orElse(null);

            if (p == null) continue;

            //Read old discount BEFORE changing anything
            int oldDiscount = p.getDiscount();     // existing discount
            int newDiscount = d.getDiscount();     // campaign discount
            int totalDiscount = oldDiscount + newDiscount; // ADD both

            // Apply only if campaign active
            if (isActive) {
                int mrp = p.getMrp();
                int finalPrice = mrp - (mrp * totalDiscount / 100);

                p.setCurrent_price(finalPrice);
                p.setDiscount(totalDiscount);   // ⭐ old + new
            }

            productRepository.save(p);
            campaignDiscountRepository.save(d);
            priceHistoryService.createHistory(p , savedCampaign);

        }

        return savedCampaign;
    }

    public Iterable<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }
}
