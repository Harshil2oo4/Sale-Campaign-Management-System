package com.example.SaleCampaignManagement.Service;

import com.example.SaleCampaignManagement.DTO.CampaignProductDTO;
import com.example.SaleCampaignManagement.DTO.CampaignRequestDTO;
import com.example.SaleCampaignManagement.DTO.ResponseDTO;
import com.example.SaleCampaignManagement.Module.*;
import com.example.SaleCampaignManagement.Repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CampaignService {
    @Autowired
    CampaignProductRepository cpRepo;

    @Autowired
    ProductRepository prodRepo;

    @Autowired
    CampaignRepository cRepo;

    @Autowired
    HistoryRepository hRepo;

    @Autowired
    RetryRepository rRepo;


    @Transactional
    public ResponseDTO addCampaign(CampaignRequestDTO dto) {

        Campaign campaign = new Campaign();
        campaign.setTitle(dto.getTitle());
        campaign.setStartDate(dto.getStartDate());
        campaign.setEndDate(dto.getEndDate());

        List<CampaignProduct> productList = new ArrayList<>();

        for (CampaignProductDTO p : dto.getProducts()) {

            CampaignProduct cp = new CampaignProduct();
            cp.setProductId(p.getProductId());
            cp.setDiscount(p.getDiscount());

            productList.add(cp);
        }

        campaign.setProducts(productList);

        cRepo.save(campaign);

        return new ResponseDTO(null, "Campaign Added", HttpStatus.OK);
    }


//    @Scheduled(cron = "0 42 18 * * ?", zone = "Asia/Kolkata")
//    @Transactional
//    public void startCampaign() {
//
//        List<Campaign> campaigns = cRepo.findCampaigns(LocalDate.now());
//        for(Campaign c : campaigns){
//            prodRepo.startTodayCampaigns(c.getCampaign_id());
//            int history = prodRepo.insertHistory(true);
//
//            System.out.println("All today campaigns applied.");
//            System.out.println("History inserted: " + history);
//        }
//    }

    @Scheduled(cron = "0 46 18 * * ?", zone = "Asia/Kolkata")
    @Transactional
    public void startCampaign() {

        prodRepo.startTodayCampaigns();
        int history = prodRepo.insertHistory(true);

        System.out.println("All today campaigns applied.");
        System.out.println("History inserted: " + history);
    }

    @Scheduled(cron = "0 27 16 * * ?", zone = "Asia/Kolkata")
    @Transactional
    public void endCampaign() {

        int updatedRows = prodRepo.endTodayCampaigns();
        int history = prodRepo.insertHistory(false);

        System.out.println("Ended campaigns updated rows: " + updatedRows);
        System.out.println("End history inserted rows: " + history);
    }


//    ---------- normal methods using inner loop----------

//    public ResponseDTO addCampaign(Campaign c){
//        cRepo.save(c);
//        return new ResponseDTO(null,"Campaign added successfully...", HttpStatus.OK);
//    }


//    @Scheduled(cron = "0 58 18 * * ?",zone = "Asia/Kolkata")
//    public void startCampaign(){
//        LocalDate today = LocalDate.now();
//
//        List<Campaign> campaigns = cRepo.findCampaigns(today);
//        if(campaigns != null){
//            for(Campaign c: campaigns){
//                List<CampaignProduct> campaignProducts = cpRepo.getProducts(c.getCampaign_id());
//                if(campaignProducts != null){
//                    for(CampaignProduct p : campaignProducts){
//                        if(p.getProductId() == 1){
//                            rRepo.save(new RetryTable(c.getCampaign_id() , p.getProductId() , 3));
//                            continue;
//                        }
//                        Product prod = prodRepo.findById(p.getProductId()).orElse(null);
//                        if(prod != null){
//                            prod.setCurrentPrice(prod.getCurrentPrice() - ((prod.getMrp()*p.getDiscount())/100));
//                            prod.setDiscount(prod.getDiscount() + p.getDiscount());
//
//                            prodRepo.save(prod);
//
//                            Product product = prodRepo.findById(p.getProductId()).orElse(null);
//                            if(product != null){
//                                hRepo.save(new History(product.getId(),LocalDate.now(),product.getCurrentPrice()));
//                            }
//                        }
//                    }
//                }
//            }
//        }
//    }


//    @Scheduled(cron = "0 59 18 * * ?",zone = "Asia/Kolkata")
//    public void endCampaign(){
//        LocalDate today = LocalDate.now();
//
//        List<Campaign> campaigns = cRepo.findEndCampaigns(today);
//        if(campaigns != null){
//            for(Campaign c : campaigns){
//                List<CampaignProduct> campaignProducts = cpRepo.getProducts(c.getCampaign_id());
//                if(campaignProducts != null){
//                    for(CampaignProduct p : campaignProducts){
//                        Product prod = prodRepo.findById(p.getProductId()).orElse(null);
//                        if(prod != null){
//                            prod.setCurrentPrice(prod.getCurrentPrice() + (prod.getMrp()*p.getDiscount()/100));
//                            prod.setDiscount(prod.getDiscount() - p.getDiscount());
//
//                            prodRepo.save(prod);
//                            Product product = prodRepo.findById(prod.getId()).orElse(null);
//                            if(product != null){
//                                hRepo.save(new History(product.getId(),LocalDate.now(),product.getCurrentPrice()));
//                            }
//                        }
//                    }
//                }
//            }
//        }
//    }



//    ---------- trying multiple cases using this method---------

//    @Scheduled(cron = "0 58 18 * * ?",zone = "Asia/Kolkata")
//    public void startCampaign(){
//        LocalDate today = LocalDate.now();
//
//        List<Campaign> campaigns = cRepo.findCampaigns(today);
//        try{
//            for(Campaign c: campaigns){
//                List<CampaignProduct> campaignProducts = cpRepo.getProducts(c.getCampaign_id());
//                try{
//                    for(CampaignProduct p : campaignProducts){
//                        Product prod = prodRepo.findById(p.getProductId()).orElse(null);
//                        try{
//                            prod.setCurrentPrice(prod.getCurrentPrice() - ((prod.getMrp()*p.getDiscount())/100));
//                            prod.setDiscount(prod.getDiscount() + p.getDiscount());
//
//                            prodRepo.save(prod);
//
//                            Product product = prodRepo.findById(p.getProductId()).orElse(null);
//                            try{
//                                hRepo.save(new History(product.getId(),LocalDate.now(),product.getCurrentPrice()));
//                            }catch (NullPointerException e){
//                                e.printStackTrace();
//                            }
//                        }catch(NullPointerException e){
//                            e.printStackTrace();
//                        }
//                    }
//                }catch(NullPointerException e){
//                    e.printStackTrace();
//                }
//            }
//        }catch(NullPointerException e){
//            e.printStackTrace();
//        }
//
//    }
}
