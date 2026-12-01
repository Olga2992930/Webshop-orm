package com.olga.webshop_orm.bestallning;

import com.olga.webshop_orm.kund.Kund;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bestallning")
public class Bestallning {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bestallning_id")
    private Integer bestallningId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "kund_id", nullable = false)
    private Kund kund;

    @Column(name = "bestalld", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime bestalld;

    @Column(name = "status", nullable = false, length = 20)
    private String status = "ny";

    @OneToMany(mappedBy = "bestallning", fetch = FetchType.LAZY)
    private List<Bestallningsrad> bestallningsrader = new ArrayList<>();

    // Krävs av JPA när objekt skapas från databasrader.
    protected Bestallning() {
    }

    public Bestallning(Kund kund) {
        this.kund = kund;
    }

    public Integer getBestallningId() {
        return bestallningId;
    }

    public Kund getKund() {
        return kund;
    }

    public OffsetDateTime getBestalld() {
        return bestalld;
    }

    public String getStatus() {
        return status;
    }

    public List<Bestallningsrad> getBestallningsrader() {
        return bestallningsrader;
    }
}
