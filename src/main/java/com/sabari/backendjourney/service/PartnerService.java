package com.sabari.backendjourney.service;

import com.sabari.backendjourney.dto.PartnerResponseDTO;
import com.sabari.backendjourney.exception.DuplicatePartnerEmailException;
import com.sabari.backendjourney.exception.PartnerNotFoundException;
import com.sabari.backendjourney.model.Partner;
import com.sabari.backendjourney.repositary.PartnerRepository;
import com.sabari.backendjourney.dto.PartnerRequestDTO;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class PartnerService {
    private final PartnerRepository partnerRepository;
    private final NotificationService notificationService;
    private final AtomicInteger atomicInteger = new AtomicInteger(101);

    public PartnerService(
            PartnerRepository partnerRepository,
            @Qualifier("whatsappNotificationService") NotificationService notificationService) {
        this.partnerRepository = partnerRepository;
        this.notificationService = notificationService;
    }

    public PartnerResponseDTO getPartner(int id) {
        Partner partner = partnerRepository.getPartnerInfo(id);

        if (partner == null) {
            throw new PartnerNotFoundException("Partner not found with the id : " + id);
        }
        PartnerResponseDTO partnerResponseDTO = new PartnerResponseDTO();
        partnerResponseDTO.setId(partner.getId());
        partnerResponseDTO.setName(partner.getName());
        partnerResponseDTO.setEmail(partner.getEmail());
        return partnerResponseDTO;
    }

    @Value("${partner.system.name}")
    private String systemName;

    public String getSystemName() {
        return systemName;
    }

    //    public void createPartner(Partner partner){
    //        partnerRepository.setPartner(partner);
    //    }

    @PostConstruct
    public void init() {
        System.out.println("PartnerService bean initiated");
    }

    @PreDestroy
    public void cleanUp() {
        System.out.println("Partnership bean destroyed");
    }

    public void createPartner(PartnerRequestDTO requestDTO) {
        Partner partner = new Partner();
        if (isDuplicateEmail(requestDTO.getEmail())) {
            throw new DuplicatePartnerEmailException("The provided email is already present");
        }
        partner.setEmail(requestDTO.getEmail());
        partner.setStatus(requestDTO.getStatus());
        partner.setId(atomicInteger.getAndIncrement());
        partner.setName(requestDTO.getName());

        partnerRepository.setPartner(partner);
        notificationService.sendNotificationMessage("Welcome to the Company");
    }

    public void updatePartner(int id, PartnerRequestDTO requestDTO) {
        Partner partner = partnerRepository.getPartnerInfo(id);
        if (partner == null) {
            throw new PartnerNotFoundException("Partner not found with the id : " + id);
        }
        if (isDuplicateEmail(requestDTO.getEmail(), id)) {
            throw new DuplicatePartnerEmailException("The provided email is already present");
        }
        partner.setEmail(requestDTO.getEmail());
        partner.setName(requestDTO.getName());
        partner.setStatus(requestDTO.getStatus());

        notificationService.sendNotificationMessage("Company Information Updated");
    }

    public void deletePartner(int id) {
        Partner partner = partnerRepository.getPartnerInfo(id);
        if (partner == null) {
            throw new PartnerNotFoundException("Partner not found with the id : " + id);
        }
        partnerRepository.deletePartner(id);
    }

    public boolean isDuplicateEmail(String email) {
        List<Partner> partnerList = partnerRepository.getPartner();
        for (Partner partner : partnerList) {
            if (email.equalsIgnoreCase(partner.getEmail())) {
                return true;
            }
        }
        return false;
    }

    public boolean isDuplicateEmail(String email, int id) {
        List<Partner> partnerList = partnerRepository.getPartner();
        for (Partner partner : partnerList) {
            if (partner.getId() != id && email.equalsIgnoreCase(partner.getEmail())) {
                return true;
            }
        }
        return false;
    }
}
