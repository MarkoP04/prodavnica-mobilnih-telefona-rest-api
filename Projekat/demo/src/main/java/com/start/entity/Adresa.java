package com.start.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "adresa")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Adresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "grad")
    private String grad;
    @Column(name = "ulica")
    private String ulica;
    @Column(name = "stan")
    private int stan;
    @Column(name = "postanski_br")
    private int postanskiBr;

}
