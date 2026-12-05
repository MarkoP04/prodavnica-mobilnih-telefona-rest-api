package com.start.service;

import com.start.dao.NarudzbinaRepository;
import com.start.dao.ProizvodRepository;
import com.start.dto.NaruciRequestDTO;
import com.start.dto.NarudzbinaDTO;
import com.start.dto.PlacanjaDTO;
import com.start.dto.StatusiDTO;
import com.start.entity.Kupac;
import com.start.entity.Narudzbina;
import com.start.entity.Pomocna;
import com.start.entity.Proizvod;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class NarudzbinaServiceImpl implements NarudzbinaService {

    private final NarudzbinaRepository narudzbinaRepository;

    private final ProizvodRepository proizvodRepository;

    @Override
    public List<StatusiDTO> getStatusi() {
        log.info("Prikazivanje statusa svih narudzbina.");
        return narudzbinaRepository.findAll()
                .stream()
                .map(narudzbina -> new StatusiDTO(
                        narudzbina.getId(),
                        narudzbina.getStatus()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public List<PlacanjaDTO> getPlacanja() {
        log.info("Prikazivanje nacina placanja svih narudzbina.");
        return narudzbinaRepository.findAll()
                .stream()
                .map(narudzbina -> new PlacanjaDTO(
                        narudzbina.getId(),
                        narudzbina.getStatusPlacanja(),
                        narudzbina.getNacinPlacanja()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public Narudzbina save(Narudzbina narudzbina) {
        log.info("Pokusaj cuvanja narudzbine: {}", narudzbina);
        try {
            Narudzbina saved = narudzbinaRepository.save(narudzbina);
            log.info("Narudzbina je uspesno sacuvana: {}", saved);
            return saved;
        } catch (Exception e) {
            log.error("Doslo je do greske pri cuvanju narudzbine: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public Optional<Narudzbina> findById(Integer id) {
        log.info("Pokusaj nalazenja narudzbine sa ID: {}", id);
        if (narudzbinaRepository.existsById(id)) {
            Optional<Narudzbina> narudzbina = narudzbinaRepository.findById(id);
            log.info("Narudzbina sa ID: {} je uspesno nadjena.", id);
            return narudzbina;
        }
        log.info("Kupac sa ID: {} nije nadjen.", id);
        return Optional.empty();
    }

    @Override
    public Optional<Narudzbina> updateNarudzbina(Integer id, Narudzbina narudzbina) {
        log.info("Pokusaj azuriranja narudzbine sa ID: {}", id);
        if (narudzbinaRepository.existsById(id)) {
            Narudzbina updated = narudzbinaRepository.save(narudzbina);
            log.info("Narudzbina sa ID: {} je uspesno azurirana.", id);
            return Optional.of(updated);
        }
        log.warn("Narudzbina sa ID: {} nije nadjena.", id);
        return Optional.empty();
    }

    @Override
    public List<NarudzbinaDTO> getAllNarudzbine() {
        log.info("Prikazivanje svih narudzbina.");
        return narudzbinaRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<Pomocna> getNarudzbina(Integer id) {
        log.info("Prikazivanje svih proizvoda narudzbine sa ID: {}", id);
        Optional<Narudzbina> optionalNarudzbina = narudzbinaRepository.findById(id);
        if (optionalNarudzbina.isPresent()) {
            List<Pomocna> pomocne = optionalNarudzbina.get().getPomocne();
            if (pomocne.isEmpty()) {
                log.info("Nije nadjen ni jedan proizvod u narudzbini sa ID: {}", id);
            } else {
                log.info("Pronadjeno {} proizvoda za narudzbinu sa ID: {}", pomocne.size(), id);
            }
            return pomocne;
        }
        log.warn("Narudzbina sa ID: {} nije pronadjena. Vraca se prazna lista.", id);
        return Collections.emptyList();
    }

    @Override
    public void naruciProizvod(NaruciRequestDTO dto) {
        Narudzbina narudzbina = narudzbinaRepository.findById(dto.getNarudzbinaId())
                .orElseThrow(() -> new RuntimeException("Narudzbina nije nadjena."));

        Proizvod proizvod = proizvodRepository.findById(dto.getProizvodId())
                .orElseThrow(() -> new RuntimeException("Proizvod nije nadjen."));

        proizvod.smanjiNaStanju(dto.getKolicina());

        Pomocna pomocna = new Pomocna();
        pomocna.setNarudzbina(narudzbina);
        pomocna.setProizvod(proizvod);
        pomocna.setKolicina(dto.getKolicina());
        int novaCena = pomocna.getCena() + (proizvod.getCena() * dto.getKolicina());
        pomocna.setCena(novaCena);

        narudzbina.getPomocne().add(pomocna);

        narudzbinaRepository.save(narudzbina);
        log.info("Proizvod je dodat u narudzbinu.");
    }

    @Override
    public void otkaziNarudzbinu(Integer narudzbinaId) {
        Narudzbina narudzbina = narudzbinaRepository.findById(narudzbinaId)
                .orElseThrow(() -> new RuntimeException("Narudzbina nije pronadjena."));

        for (Pomocna pomocna : narudzbina.getPomocne()) {
            Proizvod proizvod = pomocna.getProizvod();
            int novaKolicina = proizvod.getNaStanju() + pomocna.getKolicina();
            proizvod.setNaStanju(novaKolicina);
        }
        narudzbinaRepository.delete(narudzbina);
        log.info("Narudzbina je otkazana.");
    }

    // Pomocne metode

    @Override
    public NarudzbinaDTO convertToDTO(Narudzbina narudzbina) {
        return new NarudzbinaDTO(
                narudzbina.getId(),
                narudzbina.getStatus(),
                narudzbina.getDatum(),
                narudzbina.getNacinPlacanja(),
                narudzbina.getStatusPlacanja(),
                narudzbina.getKupac().getId(),
                narudzbina.getKupac().getUsername(),
                narudzbina.getKupac().getEmail(),
                narudzbina.getKupac().getTelefon()
        );
    }

    @Override
    public List<Narudzbina> findAll() {
        return narudzbinaRepository.findAll();
    }
}
