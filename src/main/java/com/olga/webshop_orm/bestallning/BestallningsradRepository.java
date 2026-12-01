package com.olga.webshop_orm.bestallning;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BestallningsradRepository
        extends JpaRepository<Bestallningsrad, BestallningsradId> {
}
