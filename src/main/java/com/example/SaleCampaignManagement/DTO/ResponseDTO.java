package com.example.SaleCampaignManagement.DTO;

import com.example.SaleCampaignManagement.Module.Product;
import org.springframework.http.HttpStatus;

import java.util.List;

public class ResponseDTO {
    private List<Product> products;
    private String msg;
    private HttpStatus status;

    public ResponseDTO(List<Product> body, String msg, HttpStatus status) {
        this.products = body;
        this.msg = msg;
        this.status = status;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
