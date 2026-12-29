package com.sabari.backendjourney.controller;

import com.sabari.backendjourney.dto.PartnerRequestDTO;
import com.sabari.backendjourney.dto.PartnerResponseDTO;
import com.sabari.backendjourney.model.Partner;
import com.sabari.backendjourney.service.NotificationService;
import com.sabari.backendjourney.service.PartnerService;
import com.sabari.backendjourney.service.SmsNotificationService;
import com.sabari.backendjourney.service.WhatsappNotificationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PartnerController {
    private final PartnerService partnerService;

    public PartnerController(PartnerService partnerService) {
        this.partnerService = partnerService;
    }

    //    @GetMapping("/partnerInfo")
    //    public String getPartnerInfo() {
    //        Partner partner = partnerService.getPartner();
    //        return "Name: " + partner.getName() + " Status: " + partner.getStatus()
    //                + " Email:" + partner.getEmail() + " System Name: " + partnerService.getSystemName();
    //    }

    //     @GetMapping("/partners")
    //    public String getPartners(){
    //         return "Getting Partner";
    //     }

    @PostMapping("/createPartner")
    public ResponseEntity<String> createPartners(@Valid @RequestBody PartnerRequestDTO requestDTO) {
        partnerService.createPartner(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(requestDTO.getName() + " Partner Created");
    }

    @GetMapping("/partners/{id}")
    public ResponseEntity<PartnerResponseDTO> getPartner(@PathVariable int id) {
        PartnerResponseDTO partner = partnerService.getPartner(id);

        if (partner != null) {
            return ResponseEntity.ok(partner);
        }

        return ResponseEntity.notFound().build();
    }

    @PutMapping("/updatePartner/{id}")
    public ResponseEntity<String> updatePartner(
            @PathVariable int id, @Valid @RequestBody PartnerRequestDTO requestDTO) {
        partnerService.updatePartner(id, requestDTO);
        return ResponseEntity.status(200).body("Company Id : " + id + "Updated");
    }

    @DeleteMapping("/deletePartner/{id}")
    public ResponseEntity<String> deletePartner(@PathVariable int id) {
        partnerService.deletePartner(id);
        return ResponseEntity.status(200).body("Company Deleted");
    }

    @GetMapping(value = "/partners", params = "status")
    public String getActivePartners(@RequestParam String status) {
        return "Status" + status;
    }
}
