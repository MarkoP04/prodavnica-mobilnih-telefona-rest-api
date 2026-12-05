package com.start.controller;

import com.start.dto.KupacRequestDTO;
import com.start.entity.Kupac;
import com.start.service.KupacService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/kupac")
@RequiredArgsConstructor
public class KupacController {

    /* URIs:
    findAll: /kupac/
    findByUsername: /kupac/{username}
    findById: /kupac/{id}
    create: /kupac/create-direct      pravljenje kupac entiteta
    createKupac: /kupac/create        povezivanje postojeceg kupca i adrese
    deleteById: /kupac/delete/{id}
    updateKupac: /kupac/update/{id}
     */

    private final KupacService kupacService;

    @GetMapping("/")
    public List<Kupac> findAll() {
        return kupacService.findAll();
    }

    @GetMapping("/{username}")
    public Optional<Kupac> findByUsername(@PathVariable String username) {
        return kupacService.findByUsername(username);
    }

    @RequestMapping("/{id}")
    public Optional<Kupac> findById(@PathVariable Integer id) {
        return kupacService.findById(id);
    }

    @PostMapping("/create-direct")
    public Kupac create(@RequestBody Kupac kupac) {
        return kupacService.save(kupac);
    }

    @PostMapping("/create")
    public void createKupac(@RequestBody KupacRequestDTO dto) {
        kupacService.createKupac(dto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Integer id) {
        kupacService.deleteById(id);
    }

    @RequestMapping(method = RequestMethod.PATCH, value = "/update/{id}")
    public Optional<Kupac> updateKupac(@PathVariable Integer id, @RequestBody Kupac kupac) {
        return kupacService.updateKupac(id, kupac);
    }
}
