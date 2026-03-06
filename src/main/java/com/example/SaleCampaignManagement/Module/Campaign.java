package com.example.SaleCampaignManagement.Module;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "campaign")
public class Campaign {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int campaign_id;
    private LocalDate startDate;
    private LocalDate endDate;
    private String title;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "fk_campaign_id",referencedColumnName = "campaign_id")
    private List<CampaignProduct> products;

    public int getCampaign_id() {
        return campaign_id;
    }

    public void setCampaign_id(int campaign_id) {
        this.campaign_id = campaign_id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<CampaignProduct> getProducts() {
        return products;
    }

    public void setProducts(List<CampaignProduct> products) {
        this.products = products;
    }
}
