package com.reto_tecnico.bpipersonas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DocumentTypeDto {
    private Long idTipoDocumento;
    private String descripcionGeneral;
}
