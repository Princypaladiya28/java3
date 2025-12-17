package com.example.Sale_Campion_Management.Service;

import com.example.Sale_Campion_Management.Model.Campaign;
import com.example.Sale_Campion_Management.Model.PriceHistory;
import com.example.Sale_Campion_Management.Model.Product;
import com.example.Sale_Campion_Management.Repository.PriceHistoryRepository;
import com.example.Sale_Campion_Management.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PriceHistoryService {
    @Autowired
    private PriceHistoryRepository priceHistoryRepository;
    @Autowired
    private ProductRepository productRepository;
    public void createHistory(Product product, Campaign campaign) {
        PriceHistory ph = new PriceHistory();
        ph.setProduct(product);
        ph.setCampaign(campaign);
        ph.setMrp(product.getMrp());
        ph.setCurrent_price(product.getCurrent_price());
        ph.setStartdate(campaign.getStartdate());
        ph.setEnddate(campaign.getEnddate());
        ph.setDiscount(product.getDiscount());
        priceHistoryRepository.save(ph);
    }
    public java.util.List<PriceHistory> getByProduct(int id) {
        Product p = productRepository.findById(id).orElse(null);
        if (p == null) return null;

        return priceHistoryRepository.findByProduct(p);

    }
}