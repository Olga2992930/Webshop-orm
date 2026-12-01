package com.olga.webshop_orm.bestallning;

import java.io.Serializable;
import java.util.Objects;

public class BestallningsradId implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer bestallningId;
    private Integer produktId;

    // Krävs av JPA för en sammansatt primärnyckel.
    public BestallningsradId() {
    }

    public BestallningsradId(Integer bestallningId, Integer produktId) {
        this.bestallningId = bestallningId;
        this.produktId = produktId;
    }

    public Integer getBestallningId() {
        return bestallningId;
    }

    public Integer getProduktId() {
        return produktId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof BestallningsradId that)) {
            return false;
        }
        return Objects.equals(bestallningId, that.bestallningId)
                && Objects.equals(produktId, that.produktId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bestallningId, produktId);
    }
}
