package com.sabari.backendjourney.repositary;

import com.sabari.backendjourney.model.Partner;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PartnerRepository {
    private final List<Partner> partners = new ArrayList<>();

    public Partner getPartnerInfo(int id) {
        for (Partner partner : partners) {
            if (partner.getId() == id) {
                return partner;
            }
        }
        return null;
    }

    public void setPartner(Partner partner) {
        partners.add(partner);
    }

    public List<Partner> getPartner() {
        return List.copyOf(partners);
    }

    public void deletePartner(int id) {
        partners.removeIf(partner -> partner.getId() == id);
    }
}
