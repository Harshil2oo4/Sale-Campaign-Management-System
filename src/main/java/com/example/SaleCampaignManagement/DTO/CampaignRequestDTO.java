package com.example.SaleCampaignManagement.DTO;

//import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

public class CampaignRequestDTO {
    private String title;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<CampaignProductDTO> products;

    public CampaignRequestDTO(String title, LocalDate startDate, LocalDate endDate, List<CampaignProductDTO> products) {
        this.title = title;
        this.startDate = startDate;
        this.endDate = endDate;
        this.products = products;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public List<CampaignProductDTO> getProducts() {
        return products;
    }

    public void setProducts(List<CampaignProductDTO> products) {
        this.products = products;
    }
}
