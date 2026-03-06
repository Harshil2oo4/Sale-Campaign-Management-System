package com.example.SaleCampaignManagement.Service;

import com.example.SaleCampaignManagement.DTO.ResponseDTO;
import com.example.SaleCampaignManagement.Module.Product;
import com.example.SaleCampaignManagement.Repository.ProductRepository;
import com.opencsv.CSVWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import jakarta.mail.internet.MimeMessage;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepository repo;

//    @Autowired
//    private JavaMailSender mailSender;

    public ResponseDTO addProducts(List<Product> products){
        repo.saveAll(products);
//        sendMailToAdmin(products);
        return new ResponseDTO(null,"Products added successfully...", HttpStatus.OK);
    }

//    public void sendMailToAdmin(List<Product> p){
//        try{
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper = new MimeMessageHelper(message,true);
//
//            helper.setTo("harshnada11@gmail.com");
//            helper.setSubject("New Products Report CSV");
//            helper.setText("Please check new added products...");
//
//            // Generate CSV
//            byte[] csvBytes = generateCsv(p);
//
//            // Add attachment
//            helper.addAttachment(
//                    "products_" + LocalDate.now() + ".csv",
//                    new ByteArrayResource(csvBytes),
//                    "text/csv"
//            );
//
//            mailSender.send(message);
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//    }

//    public byte[] generateCsv(List<Product> products) throws Exception {
//
//        ByteArrayOutputStream out = new ByteArrayOutputStream();
//        OutputStreamWriter writer = new OutputStreamWriter(out, StandardCharsets.UTF_8);
//
//        CSVWriter csvWriter = new CSVWriter(writer);
//
//        // Header
//        String[] header = {"id", "name", "mrp", "currentPrice", "discount", "inventory_count"};
//        csvWriter.writeNext(header);
//
//        // Data rows
//        for (Product p : products) {
//            String[] data = {
//                    String.valueOf(p.getId()),
//                    p.getName(),
//                    String.valueOf(p.getMrp()),
//                    String.valueOf(p.getCurrentPrice()),
//                    String.valueOf(p.getDiscount()),
//                    String.valueOf(p.getInventoryCount())
//            };
//            csvWriter.writeNext(data);
//        }
//
//        csvWriter.close();
//
//        return out.toByteArray();  // ✅ return byte[]
//    }
//
    public ResponseDTO showProducts(int page, int size) {
        Page<Product> res = repo.findAll(PageRequest.of(page, size));

        return new ResponseDTO(
                res.getContent(),   // ✅ List<Product>
                "Products fetched successfully...",
                HttpStatus.OK
        );
    }
}
