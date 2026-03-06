package com.example.SaleCampaignManagement.Repository;

import com.example.SaleCampaignManagement.Module.Campaign;
import com.example.SaleCampaignManagement.Module.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
    @Modifying
    @Transactional
    @Query(value = "UPDATE product SET currentPrice=?1 WHERE id=?2",nativeQuery = true)
    void updatePriceForSale();

    @Modifying
    @Query(value = """
                UPDATE product p
                JOIN campaign_product cp ON p.id = cp.product_id
                JOIN campaign c ON cp.fk_campaign_id = c.campaign_id
                SET 
                p.discount = p.discount + cp.discount,
                p.current_price = p.mrp - ((p.mrp * (p.discount + cp.discount)) / 100)
                WHERE c.start_date = curdate()
                """, nativeQuery = true)
    int startTodayCampaigns();

    @Modifying
    @Query(value = """
                UPDATE product p
                JOIN campaign_product cp ON p.id = cp.product_id
                JOIN campaign c ON cp.fk_campaign_id = c.campaign_id
                SET 
                p.discount = p.discount - cp.discount,
                p.current_price = p.mrp - ((p.mrp * (p.discount - cp.discount)) / 100)
                WHERE c.end_date = CURRENT_DATE
                """, nativeQuery = true)
    int endTodayCampaigns();

    @Modifying
    @Query(value = """
                INSERT INTO history (product_id, date, price)
                SELECT p.id, CURRENT_DATE, p.current_price
                FROM product p
                JOIN campaign_product cp ON p.id = cp.product_id
                JOIN campaign c ON cp.fk_campaign_id = c.campaign_id
                WHERE 
                (:isStart = true AND c.start_date = CURRENT_DATE)
                OR
                (:isStart = false AND c.end_date = CURRENT_DATE)
                """, nativeQuery = true)
    int insertHistory(boolean isStart);
}
