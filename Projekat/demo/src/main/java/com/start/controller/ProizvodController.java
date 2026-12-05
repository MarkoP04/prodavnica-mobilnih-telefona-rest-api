package com.start.controller;

import com.start.entity.Proizvod;
import com.start.service.ProizvodService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/proizvod")
@RequiredArgsConstructor
public class ProizvodController {

    /* URIs:
    findAll: /proizvod/
    findByNaziv: /proizvod/{naziv}
    findById: /proizvod/{id}
    create: /proizvod/create
    deleteById: /proizvod/delete/{id}
    updateProizvod: /proizvod/update/{id}
     */

    private final ProizvodService proizvodService;

    @GetMapping("/")
    public List<Proizvod> findAll() {
        return proizvodService.findAll();
    }

    @GetMapping("/{naziv}")
    public Optional<Proizvod> findByNaziv(@PathVariable String naziv) {
        return proizvodService.findByNaziv(naziv);
    }

    @RequestMapping("/{id}")
    public Optional<Proizvod> findById(@PathVariable Integer id) {
        return proizvodService.findById(id);
    }

    @PostMapping("/create")
    public Proizvod create(@RequestBody Proizvod proizvod) {
        return proizvodService.save(proizvod);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Integer id) {
        proizvodService.deleteById(id);
    }

    @RequestMapping(method = RequestMethod.PATCH, value = "/update/{id}")
    public Optional<Proizvod> updateProizvod(@PathVariable Integer id, @RequestBody Proizvod proizvod) {
        return proizvodService.updateProizvod(id, proizvod);
    }
}
