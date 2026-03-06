package com.example.SaleCampaignManagement.Repository;

import com.example.SaleCampaignManagement.Module.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface CampaignRepository extends JpaRepository<Campaign,Integer> {

    @Query(value = "SELECT * FROM campaign WHERE start_date=?1",nativeQuery = true)
    List<Campaign> findCampaigns(LocalDate today);

    @Query(value = "SELECT * FROM campaign WHERE end_date=?1",nativeQuery = true)
    List<Campaign> findEndCampaigns(LocalDate today);
}
