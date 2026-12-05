package com.start.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "pomocna")
@Data
public class Pomocna {

    // POMOCNA TABELA
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "kolicina")
    private int kolicina;
    @Column(name = "cena") //Cena proizvoda u vreme narudzbine
    private int cena;
    @ManyToOne
    @JoinColumn(name = "id_narudzbina")
    @JsonIgnore
    private Narudzbina narudzbina;
    @ManyToOne
    @JoinColumn(name = "id_proizvod")
    private Proizvod proizvod;

}
