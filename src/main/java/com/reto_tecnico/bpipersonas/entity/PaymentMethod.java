package com.reto_tecnico.bpipersonas.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class PaymentMethod {
    @Id
    @Column(name = "id_comportamiento_pago")
    private Long idComportamientoPago;
    @NotBlank
    @Column(name = "descripcion_general")
    private String descripcionGeneral;
}
