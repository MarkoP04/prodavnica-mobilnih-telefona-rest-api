package com.start.service;

import com.start.entity.Proizvod;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ProizvodService {
    List<Proizvod> findAll();
    Proizvod save(Proizvod proizvod);
    void deleteById(Integer id);
    Optional<Proizvod> findById(Integer id);
    Optional<Proizvod> updateProizvod(Integer id, Proizvod proizvod);
    Optional<Proizvod> findByNaziv(String naziv);
}
