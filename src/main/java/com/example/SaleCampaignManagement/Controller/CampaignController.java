package com.example.SaleCampaignManagement.Controller;

import com.example.SaleCampaignManagement.DTO.CampaignRequestDTO;
import com.example.SaleCampaignManagement.DTO.ResponseDTO;
import com.example.SaleCampaignManagement.Module.Campaign;
import com.example.SaleCampaignManagement.Service.CampaignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("saleCampaign")
public class CampaignController {
    @Autowired
    CampaignService service;

    @PostMapping("addCampaign")
    public ResponseDTO addCampaign(@RequestBody CampaignRequestDTO dto){
        return service.addCampaign(dto);
    }
}
