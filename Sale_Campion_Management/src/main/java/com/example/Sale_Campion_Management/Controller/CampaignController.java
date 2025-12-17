package com.example.Sale_Campion_Management.Controller;

import com.example.Sale_Campion_Management.Model.Campaign;
import com.example.Sale_Campion_Management.Service.CampaignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/campaign")
public class CampaignController {
    @Autowired
    public CampaignService campaignService;
    @PostMapping("/create")
    public Campaign createcampaign(@RequestBody Campaign campaign){
        return campaignService.createcamaign(campaign);
    }
}
