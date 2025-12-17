package com.example.Sale_Campion_Management.Controller;
import com.example.Sale_Campion_Management.Model.PriceHistory;
import com.example.Sale_Campion_Management.Service.PriceHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/pricehistory")
public class PriceHistoryController {
    @Autowired
    private PriceHistoryService priceHistoryService;
    @GetMapping("/product/{productId}")
    public List<PriceHistory> getHistory(@PathVariable int productId) {
        return priceHistoryService.getByProduct(productId);
    }
}
