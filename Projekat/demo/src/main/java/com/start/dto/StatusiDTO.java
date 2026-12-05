package com.start.dto;

import com.start.entity.Enums.StatusNarudzbine;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatusiDTO {
    private int id;
    private StatusNarudzbine statusNarudzbine;
}
