package com.start.dto;

import com.start.entity.Enums.NacinPlacanja;
import com.start.entity.Enums.StatusNarudzbine;
import com.start.entity.Enums.StatusPlacanja;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NarudzbinaDTO {
    private int id;
    private StatusNarudzbine status;
    private LocalDateTime datum;
    private NacinPlacanja nacinPlacanja;
    private StatusPlacanja statusPlacanja;

    private int KupacId;
    private String username;
    private String email;
    private int telefon;
}
