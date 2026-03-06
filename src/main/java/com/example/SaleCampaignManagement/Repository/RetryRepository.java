package com.example.SaleCampaignManagement.Repository;

import com.example.SaleCampaignManagement.Module.RetryTable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RetryRepository extends JpaRepository<RetryTable , Integer> {
}
