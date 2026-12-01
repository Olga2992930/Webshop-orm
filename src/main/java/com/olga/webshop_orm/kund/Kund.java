package com.olga.webshop_orm.kund;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.OffsetDateTime;

@Entity
@Table(name = "kund")
public class Kund {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "kund_id")
    private Integer kundId;

    @Column(name = "fornamn", nullable = false, length = 50)
    private String fornamn;

    @Column(name = "efternamn", nullable = false, length = 50)
    private String efternamn;

    @Column(name = "epost", nullable = false, unique = true, length = 255)
    private String epost;

    @Column(name = "ort", length = 50)
    private String ort;

    @Column(name = "skapad", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime skapad;

    // Krävs av JPA när objekt skapas från databasrader.
    protected Kund() {
    }

    public Integer getKundId() {
        return kundId;
    }

    public String getFornamn() {
        return fornamn;
    }

    public String getEfternamn() {
        return efternamn;
    }

    public String getEpost() {
        return epost;
    }

    public String getOrt() {
        return ort;
    }

    public OffsetDateTime getSkapad() {
        return skapad;
    }
}
