package com.start.dao;

import com.start.entity.Proizvod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProizvodRepository extends JpaRepository<Proizvod, Integer> {
    Optional<Proizvod> findByNaziv(String naziv);
}
