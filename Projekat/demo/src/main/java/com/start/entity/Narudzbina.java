package com.start.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.start.entity.Enums.NacinPlacanja;
import com.start.entity.Enums.StatusNarudzbine;
import com.start.entity.Enums.StatusPlacanja;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "narudzbina")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Narudzbina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private StatusNarudzbine status;
    @Column(name = "datum")
    private LocalDateTime datum;
    @Column(name = "nacin_placanja")
    @Enumerated(EnumType.STRING)
    private NacinPlacanja nacinPlacanja;
    @Column(name = "status_placanja")
    @Enumerated(EnumType.STRING)
    private StatusPlacanja statusPlacanja;

    @OneToOne(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE, CascadeType.DETACH, CascadeType.PERSIST, CascadeType.REFRESH})
    @JoinColumn(name = "id_kupca")
    @JsonBackReference
    private Kupac kupac;

    @PrePersist
    public void prePersist() {
        if (status == null) {
            status = StatusNarudzbine.U_OBRADI;
        }
        if (statusPlacanja == null) {
            statusPlacanja = StatusPlacanja.NEPLACENO;
        }
        if (datum == null) {
            datum = LocalDateTime.now();
        }
    }

    @OneToMany(mappedBy = "narudzbina", cascade = CascadeType.ALL)
    private List<Pomocna> pomocne = new ArrayList<>();

    @Transient
    @JsonProperty("ukupnaCena")
    public int getUkupnaCena() {
        int total = 0;
        if (pomocne != null) {

            for (Pomocna p : pomocne) {

                int cena = p.getCena();
                total += cena;
            }
        }
        return total;
    }
}
