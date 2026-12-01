package com.olga.webshop_orm.produkt;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProduktRepository extends JpaRepository<Produkt, Integer> {

    @Modifying
    @Query("""
            update Produkt p
            set p.lagersaldo = p.lagersaldo - :antal
            where p.produktId = :produktId
              and p.lagersaldo >= :antal
            """)
    int minskaLagersaldo(
            @Param("produktId") Integer produktId,
            @Param("antal") Integer antal
    );
}
