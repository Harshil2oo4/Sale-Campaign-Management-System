package com.example.SaleCampaignManagement.Repository;

import com.example.SaleCampaignManagement.Module.History;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoryRepository extends JpaRepository<History,Integer> {
}
