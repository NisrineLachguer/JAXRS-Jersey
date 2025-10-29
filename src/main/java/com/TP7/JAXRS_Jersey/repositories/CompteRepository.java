package com.TP7.JAXRS_Jersey.repositories;

import com.TP7.JAXRS_Jersey.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {

}
