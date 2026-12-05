package com.start.dto;

import com.start.entity.Enums.NacinPlacanja;
import com.start.entity.Enums.StatusPlacanja;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlacanjaDTO {
    private int id;
    private StatusPlacanja statusPlacanja;
    private NacinPlacanja nacinPlacanja;
}
