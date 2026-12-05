package com.start.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "kupac")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Kupac {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "username")
    private String username;
    @Column(name = "password")
    private String password;
    @Column(name = "ime")
    private String ime;
    @Column(name = "prezime")
    private String prezime;
    @Column(name = "email")
    private String email;
    @Column(name = "telefon")
    private int telefon;

    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "id_adresa", referencedColumnName = "id")
    private Adresa adresa;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_kupca")
    @JsonManagedReference
    private List<Narudzbina> narudzbina;

}
