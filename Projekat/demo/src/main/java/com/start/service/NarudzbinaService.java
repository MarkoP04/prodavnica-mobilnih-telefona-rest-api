package com.start.service;

import com.start.dto.NaruciRequestDTO;
import com.start.dto.NarudzbinaDTO;
import com.start.dto.PlacanjaDTO;
import com.start.dto.StatusiDTO;
import com.start.entity.Narudzbina;
import com.start.entity.Pomocna;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface NarudzbinaService {
    List<Narudzbina> findAll();
    List<StatusiDTO> getStatusi();
    List<PlacanjaDTO> getPlacanja();
    Narudzbina save(Narudzbina narudzbina);
    Optional<Narudzbina> findById(Integer id);
    Optional<Narudzbina> updateNarudzbina(Integer id, Narudzbina narudzbina);
    NarudzbinaDTO convertToDTO(Narudzbina narudzbina);
    List<NarudzbinaDTO> getAllNarudzbine();
    List<Pomocna> getNarudzbina(Integer id);
    void naruciProizvod(NaruciRequestDTO dto);
    void otkaziNarudzbinu(Integer narudzbinaId);
}
