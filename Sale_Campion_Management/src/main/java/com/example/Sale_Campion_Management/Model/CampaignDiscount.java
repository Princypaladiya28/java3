package com.example.Sale_Campion_Management.Model;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "CampaignDiscount")

public class CampaignDiscount {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private int discount;
@ManyToOne
    @JoinColumn(name = "Product_id")
    private Product product;
    @ManyToOne
    @JoinColumn(name="Campaign_id")
    @JsonBackReference
    private Campaign campaign;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Campaign getCampaign() {
        return campaign;
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }


}
