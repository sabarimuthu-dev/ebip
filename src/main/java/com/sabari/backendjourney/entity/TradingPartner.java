package com.sabari.backendjourney.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "partners")
public class TradingPartner {
    @Id int id;
}
