package com.start.service;

import com.start.dao.AdresaRepository;
import com.start.entity.Adresa;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class AdresaServiceImpl implements AdresaService {

    private final AdresaRepository adresaRepository;

    @Override
    public List<Adresa> findAll() {
        log.info("Prikazivanje svih adresa.");
        return adresaRepository.findAll();
    }

    @Override
    public Adresa save(Adresa adresa) {
        log.info("Pokusaj cuvanja adrese: {}", adresa);
        try {
            Adresa saved = adresaRepository.save(adresa);
            log.info("Adresa je uspesno sacuvana: {}", saved);
            return saved;
        } catch (Exception e) {
            log.error("Doslo je do greske pri cuvanju adrese: {}", e.getMessage(), e);
            throw e;
        }
    }


    @Override
    public void deleteById(Integer id) {
        log.info("Pokusaj brisanja adrese sa ID: {}", id);
        if (adresaRepository.existsById(id)) {
            try {
                adresaRepository.deleteById(id);
                log.info("Adresa je uspesno obrisana.");
            } catch (Exception e) {
                log.error("Doslo je do greske pri brisanju adrese: {}", e.getMessage(), e);
                throw e;
            }
        } else {
            log.info("Adresa sa ID: {} nije nadjena.", id);
        }
    }

    @Override
    public Optional<Adresa> findById(Integer id) {
        log.info("Pokusaj nalazenja adrese sa ID: {}", id);
        if (adresaRepository.existsById(id)) {
            Optional<Adresa> adresa = adresaRepository.findById(id);
            log.info("Adresa sa ID: {} je uspesno nadjena.", id);
            return adresa;
        }
        log.info("Adresa sa ID: {} ne postoji.", id);
        return Optional.empty();
    }

    @Override
    public Optional<Adresa> updateAdresa(Integer id, Adresa adresa) {
        log.info("Pokusaj azuriranja adrese sa ID: {}", id);
        if (adresaRepository.existsById(id)) {
            Adresa updated = adresaRepository.save(adresa);
            log.info("Adresa sa ID: {} je uspesno azurirana.", id);
            return Optional.of(updated);
        }
        log.warn("Adresa sa ID: {} nije nadjena.", id);
        return Optional.empty();
    }

}
