package com.start.service;

import com.start.dao.ProizvodRepository;
import com.start.entity.Proizvod;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProizvodServiceImpl implements ProizvodService {

    private final ProizvodRepository proizvodRepository;

    @Override
    public List<Proizvod> findAll() {
        log.info("Prikazivanje svih proizvoda.");
        return proizvodRepository.findAll();
    }

    @Override
    public Proizvod save(Proizvod proizvod) {
        log.info("Pokusaj cuvanja proizvoda: {}", proizvod);
        try {
            Proizvod saved = proizvodRepository.save(proizvod);
            log.info("Proizvod je uspesno sacuvan: {}", saved);
            return saved;
        } catch (Exception e) {
            log.error("Doslo je do greske pri cuvanju proizvoda: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public void deleteById(Integer id) {
        log.info("Pokusaj bisanja proizvoda sa ID: {}", id);
        if (proizvodRepository.existsById(id)) {
            try {
                proizvodRepository.deleteById(id);
                log.info("Proizvod sa ID: {} je uspesno obrisan.", id);
            } catch (Exception e) {
                log.error("Doslo je do greske pri brisanju proizvoda: {}", e.getMessage(), e);
                throw e;
            }
        } else {
            log.info("Proizvod sa ID: {} nije nadjen.", id);
        }
    }

    @Override
    public Optional<Proizvod> findById(Integer id) {
        log.info("Pokusaj nalazenja proizvoda sa ID: {}", id);
        if (proizvodRepository.existsById(id)) {
            Optional<Proizvod> proizvod = proizvodRepository.findById(id);
            log.info("Proizvod sa ID: {} je uspesno nadjen.", id);
            return proizvod;
        }
        log.info("Proizvod sa ID: {} nije nadjen.", id);
        return Optional.empty();
    }

    @Override
    public Optional<Proizvod> updateProizvod(Integer id, Proizvod proizvod) {
        log.info("Pokusaj azuriranja proizvoda sa ID: {}", id);
        if (proizvodRepository.existsById(id)) {
            Proizvod updated = proizvodRepository.save(proizvod);
            log.info("Proizvod sa ID: {} je uspesno azuriran.", id);
            return Optional.of(updated);
        }
        log.warn("Proizvod sa ID: {} nije nadjen.", id);
        return Optional.empty();
    }

    @Override
    public Optional<Proizvod> findByNaziv(String naziv) {
        log.info("Pokusaj nalazenja proizvoda pod nazivom: {}", naziv);
        if (proizvodRepository.findByNaziv(naziv).isPresent()) {
            Optional<Proizvod> proizvod = proizvodRepository.findByNaziv(naziv);
            log.info("Proizvod pod nazivom: {} je uspesno nadjen.", naziv);
            return proizvod;
        }
        log.info("Proizvod pod nazivom: {} nije nadjen.", naziv);
        return Optional.empty();
    }
}
