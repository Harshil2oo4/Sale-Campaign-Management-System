package com.example.SaleCampaignManagement.DTO;

public class CampaignProductDTO {

    private int productId;
    private int discount;

    public CampaignProductDTO(int productId, int discount) {
        this.productId = productId;
        this.discount = discount;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }
}
