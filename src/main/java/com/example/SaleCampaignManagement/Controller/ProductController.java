package com.example.SaleCampaignManagement.Controller;

import com.example.SaleCampaignManagement.DTO.ResponseDTO;
import com.example.SaleCampaignManagement.Module.Product;
import com.example.SaleCampaignManagement.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("saleCampaign")
public class ProductController {
    @Autowired
    ProductService service;

    @PostMapping("addProducts")
    public ResponseDTO addProducts(@RequestBody List<Product> products){
        return service.addProducts(products);
    }

    @GetMapping("getProducts")
    public ResponseDTO showProducts(@RequestParam("page") int page,
                                    @RequestParam("size") int size){
        return service.showProducts(page,size);
    }


}
