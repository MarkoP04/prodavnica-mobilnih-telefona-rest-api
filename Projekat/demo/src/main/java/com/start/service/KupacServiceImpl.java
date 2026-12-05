package com.start.service;

import com.start.dao.AdresaRepository;
import com.start.dao.KupacRepository;
import com.start.dto.KupacRequestDTO;
import com.start.entity.Adresa;
import com.start.entity.Kupac;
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
public class KupacServiceImpl implements KupacService {

    private final KupacRepository kupacRepository;
    private final AdresaRepository adresaRepository;

    @Override
    public List<Kupac> findAll() {
        log.info("Prikazivanje svih kupaca.");
        return kupacRepository.findAll();
    }

    @Override
    public Kupac save(Kupac kupac) {
        log.info("Pokusaj cuvanja kupca: {}", kupac);
        try {
            Kupac saved = kupacRepository.save(kupac);
            log.info("Kupac je uspesno sacuvan: {}", saved);
            return saved;
        } catch (Exception e) {
            log.error("Doslo je do greske pri cuvanju kupca: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public void createKupac(KupacRequestDTO dto) {
        log.info("Pokusaj spajanja kupca i adrese.");
        Adresa adresa = adresaRepository.findById(dto.getAdresaId())
                .orElseThrow(() -> new RuntimeException("Adresa nije pronadjena."));

        try {
            Kupac kupac = new Kupac();
            kupac.setUsername(dto.getUsername());
            kupac.setAdresa(adresa);

            kupacRepository.save(kupac);
            log.info("Novi kupac je uspesno napravljen.");
        } catch (Exception e) {
            log.error("Doslo je do greske pri pravljenju kupca: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public void deleteById(Integer id) {
        log.info("Pokusaj bisanja kupca sa ID: {}", id);
        if (kupacRepository.existsById(id)) {
            try {
                kupacRepository.deleteById(id);
                log.info("Kupac sa ID: {} je uspesno obrisan.", id);
            } catch (Exception e) {
                log.error("Doslo je do greske pri brisanju kupca: {}", e.getMessage(), e);
                throw e;
            }
        } else {
            log.info("Kupac sa ID: {} nije nadjen.", id);
        }
    }

    @Override
    public Optional<Kupac> findById(Integer id) {
        log.info("Pokusaj nalazenja kupca sa ID: {}", id);
        if (kupacRepository.existsById(id)) {
            Optional<Kupac> kupac = kupacRepository.findById(id);
            log.info("Kupac sa ID: {} je uspesno nadjen.", id);
            return kupac;
        }
        log.info("Kupac sa ID: {} nije nadjen.", id);
        return Optional.empty();
    }

    @Override
    public Optional<Kupac> updateKupac(Integer id, Kupac kupac) {
        log.info("Pokusaj azuriranja kupca sa ID: {}", id);
        if (kupacRepository.existsById(id)) {
            Kupac updated = kupacRepository.save(kupac);
            log.info("Kupac sa ID: {} je uspesno azuriran.", id);
            return Optional.of(updated);
        }
        log.warn("Kupac sa ID: {} nije nadjen.", id);
        return Optional.empty();
    }

    @Override
    public Optional<Kupac> findByUsername(String username) {
        log.info("Pokusaj nalazenja kupca sa username: {}", username);
        if (kupacRepository.findByUsername(username).isPresent()) {
            Optional<Kupac> kupac = kupacRepository.findByUsername(username);
            log.info("Kupac sa username: {} je uspesno nadjen.", username);
            return kupac;
        }
        log.info("Kupac sa username: {} nije nadjen.", username);
        return Optional.empty();
    }
}
