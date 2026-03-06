package com.example.SaleCampaignManagement.Repository;

import com.example.SaleCampaignManagement.Module.CampaignProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampaignProductRepository extends JpaRepository<CampaignProduct,Integer> {

    @Query(value = "SELECT * FROM campaign_product WHERE fk_campaign_id=?1",nativeQuery = true)
    List<CampaignProduct> getProducts(int campaignId);
}
