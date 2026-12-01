package com.olga.webshop_orm.produkt;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "produkt")
public class Produkt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "produkt_id")
    private Integer produktId;

    @Column(name = "namn", nullable = false, length = 100)
    private String namn;

    @Column(name = "pris", nullable = false, precision = 10, scale = 2)
    private BigDecimal pris;

    @Column(name = "lagersaldo", nullable = false)
    private Integer lagersaldo;

    // Krävs av JPA när objekt skapas från databasrader.
    protected Produkt() {
    }

    public Integer getProduktId() {
        return produktId;
    }

    public String getNamn() {
        return namn;
    }

    public BigDecimal getPris() {
        return pris;
    }

    public Integer getLagersaldo() {
        return lagersaldo;
    }
}
