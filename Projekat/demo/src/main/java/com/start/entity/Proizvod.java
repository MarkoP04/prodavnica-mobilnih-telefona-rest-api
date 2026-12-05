package com.start.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "proizvod")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Proizvod {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "naziv")
    private String naziv;
    @Column(name = "cena")
    private int cena;
    @Column(name = "na_stanju")
    private int naStanju;
    @Column(name = "model")
    private String model;
    @Column(name = "boja")
    private String boja;
    @Column(name = "dijagonala_ekrana")
    private String dijagonalaEkrana;
    @Column(name = "rezolucija")
    private String rezolucija;
    @Column(name = "cpu")
    private String cpu;
    @Column(name = "gpu")
    private String gpu;
    @Column(name = "ram")
    private int ram;
    @Column(name = "rom")
    private int rom;
    @Column(name = "kamera_prednja")
    private int kameraPrednja;
    @Column(name = "kamera_zadnja")
    private int kameraZadnja;
    @Column(name = "baterija")
    private int baterija;

    @OneToMany(mappedBy = "proizvod", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Pomocna> pomocne = new ArrayList<>();

    public void smanjiNaStanju(int kolicina) {
        if (this.naStanju - kolicina < 0) {
            throw new RuntimeException("Nema dovoljno proizvoda na stanju.");
        }
        this.naStanju -= kolicina;
    }
}
