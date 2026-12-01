package com.olga.webshop_orm.bestallning;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BestallningRepository extends JpaRepository<Bestallning, Integer> {

    @Query("""
            select distinct b
            from Bestallning b
            left join fetch b.bestallningsrader
            where b.kund.kundId = :kundId
            order by b.bestalld desc
            """)
    List<Bestallning> findByKundIdWithBestallningsrader(@Param("kundId") Integer kundId);
}
