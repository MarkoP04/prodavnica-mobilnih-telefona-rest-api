package com.start.controller;

import com.start.entity.Adresa;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.start.service.AdresaService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/adresa")
@RequiredArgsConstructor
public class AdresaController {

    /* URIs:
    findAll: /adresa/
    findById: /adresa/{id}
    create: /adresa/create
    deleteById: /adresa/delete/{id}
    updateAdresa: /adresa/update/{id}
     */

    private final AdresaService adresaService;

    @GetMapping("/")
    public List<Adresa> findAll() {
        return adresaService.findAll();
    }

    @RequestMapping("/{id}")
    public Optional<Adresa> findById(@PathVariable Integer id) {
        return adresaService.findById(id);
    }

    @PostMapping("/create")
    public Adresa create(@RequestBody Adresa adresa) {
        return adresaService.save(adresa);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Integer id) {
        adresaService.deleteById(id);
    }

    @RequestMapping(method = RequestMethod.PATCH, value = "/update/{id}")
    public Optional<Adresa> updateAdresa(@PathVariable Integer id, @RequestBody Adresa adresa) {
        return adresaService.updateAdresa(id, adresa);
    }
}
