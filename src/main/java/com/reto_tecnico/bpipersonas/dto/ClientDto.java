package com.reto_tecnico.bpipersonas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientDto {
    private String codigoUnico;
    private String nombres;
    private String apellidos;
    private Long tipoDocumento;
    private String numeroDocumento;
    private Long comportamientoPago;
}
