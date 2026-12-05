package com.start.controller;

import com.start.dto.NaruciRequestDTO;
import com.start.dto.NarudzbinaDTO;
import com.start.dto.PlacanjaDTO;
import com.start.dto.StatusiDTO;
import com.start.entity.Narudzbina;
import com.start.entity.Pomocna;
import com.start.service.NarudzbinaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/narudzbina")
@RequiredArgsConstructor
public class NarudzbinaController {

    /* URIs:
    getAllNarudzbine: /narudzbina/                      nalazi sve narudzbine
    getNarudzbina: /narudzbina/{id}/proizvodi           nalazi sve proizvode u jednoj narudzbini
    findById: /narudzbina/{id}
    create: /narudzbina/create
    updateNarudzbina: /narudzbina/update/{id}
    naruciProizvod: /narudzbina/naruci                  dodaje proizvod u narudzbinu
    otkaziNarudzbinu: /narudzbina/{id}/otkazi
    getStatusi: /narudzbina/statusi
    getPlacanja: /narudzbina/placanja
     */

    private final NarudzbinaService narudzbinaService;

    @GetMapping("/")
    public ResponseEntity<List<NarudzbinaDTO>> getAllNarudzbine() {
        List<NarudzbinaDTO> narudzbine = narudzbinaService.getAllNarudzbine();
        return ResponseEntity.ok(narudzbine);
    }

    @GetMapping("/{id}/proizvodi")
    public List<Pomocna> getNarudzbina(@PathVariable Integer id) {
        return narudzbinaService.getNarudzbina(id);
    }

    @RequestMapping("/{id}")
    public Optional<Narudzbina> findById(@PathVariable Integer id) {
        return narudzbinaService.findById(id);
    }

    @PostMapping("/create")
    public Narudzbina create(@RequestBody Narudzbina narudzbina) {
        return narudzbinaService.save(narudzbina);
    }

    @RequestMapping(method = RequestMethod.PATCH, value = "/update/{id}")
    public Optional<Narudzbina> updateNarudzbina(@PathVariable Integer id, @RequestBody Narudzbina narudzbina) {
        return narudzbinaService.updateNarudzbina(id, narudzbina);
    }

    @PostMapping("/naruci")
    public ResponseEntity<String> naruciProizvod(@RequestBody NaruciRequestDTO dto) {
        narudzbinaService.naruciProizvod(dto);
        return ResponseEntity.ok("Proizvod je narucen.");
    }

    @DeleteMapping("/{id}/otkazi")
    public ResponseEntity<String> otkaziNarudzbinu(@PathVariable Integer id) {
        narudzbinaService.otkaziNarudzbinu(id);
        return ResponseEntity.ok("Narudzbina je uspesno otkazana.");
    }

    @RequestMapping("/statusi")
    public ResponseEntity<List<StatusiDTO>> getStatusi() {
        List<StatusiDTO> statusi = narudzbinaService.getStatusi();
        return ResponseEntity.ok(statusi);
    }

    @RequestMapping("/placanja")
    public ResponseEntity<List<PlacanjaDTO>> getPlacanja() {
        List<PlacanjaDTO> placanja = narudzbinaService.getPlacanja();
        return ResponseEntity.ok(placanja);
    }
}
