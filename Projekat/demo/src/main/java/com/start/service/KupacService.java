package com.start.service;

import com.start.dto.KupacRequestDTO;
import com.start.entity.Kupac;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface KupacService {
    List<Kupac> findAll();
    Kupac save(Kupac kupac);
    void createKupac(KupacRequestDTO dto);
    void deleteById(Integer id);
    Optional<Kupac> findById(Integer id);
    Optional<Kupac> updateKupac(Integer id, Kupac kupac);
    Optional<Kupac> findByUsername(String username);
}