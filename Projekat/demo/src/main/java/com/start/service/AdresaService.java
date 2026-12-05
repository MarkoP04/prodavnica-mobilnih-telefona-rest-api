package com.start.service;

import com.start.entity.Adresa;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface AdresaService {
    List<Adresa> findAll();
    Adresa save(Adresa adresa);
    void deleteById(Integer id);
    Optional<Adresa> findById(Integer id);
    Optional<Adresa> updateAdresa(Integer id, Adresa adresa);
}
