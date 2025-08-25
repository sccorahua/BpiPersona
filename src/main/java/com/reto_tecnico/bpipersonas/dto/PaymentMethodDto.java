package com.reto_tecnico.bpipersonas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentMethodDto {
    private Long idPaymentMethod;
    private String descripcionGeneral;
}
