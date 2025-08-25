package com.reto_tecnico.bpipersonas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientPaymentDto {
    private String codigoUnico;
    private BigDecimal monto;
}