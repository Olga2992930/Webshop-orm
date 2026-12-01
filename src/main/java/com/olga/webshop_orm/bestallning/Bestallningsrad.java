package com.olga.webshop_orm.bestallning;

import com.olga.webshop_orm.produkt.Produkt;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "bestallningsrad")
@IdClass(BestallningsradId.class)
public class Bestallningsrad {

    @Id
    @Column(name = "bestallning_id", nullable = false)
    private Integer bestallningId;

    @Id
    @Column(name = "produkt_id", nullable = false)
    private Integer produktId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bestallning_id", nullable = false, insertable = false, updatable = false)
    private Bestallning bestallning;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produkt_id", nullable = false, insertable = false, updatable = false)
    private Produkt produkt;

    @Column(name = "antal", nullable = false)
    private Integer antal;

    @Column(name = "styckpris", nullable = false, precision = 10, scale = 2)
    private BigDecimal styckpris;

    // Krävs av JPA när objekt skapas från databasrader.
    protected Bestallningsrad() {
    }

    public Bestallningsrad(Bestallning bestallning, Produkt produkt, Integer antal, BigDecimal styckpris) {
        this.bestallningId = bestallning.getBestallningId();
        this.produktId = produkt.getProduktId();
        this.bestallning = bestallning;
        this.produkt = produkt;
        this.antal = antal;
        this.styckpris = styckpris;
    }

    public Integer getBestallningId() {
        return bestallningId;
    }

    public Integer getProduktId() {
        return produktId;
    }

    public Bestallning getBestallning() {
        return bestallning;
    }

    public Produkt getProdukt() {
        return produkt;
    }

    public Integer getAntal() {
        return antal;
    }

    public BigDecimal getStyckpris() {
        return styckpris;
    }
}
