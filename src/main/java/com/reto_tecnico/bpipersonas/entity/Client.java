package com.reto_tecnico.bpipersonas.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Client {
    @Id
    @Size(min=10,max=10)
    private String codigoUnico;
    @NotBlank
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "{javax.validation.constraints.NotNull.message}")
    private String nombres;
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "{javax.validation.constraints.NotNull.message}")
    @NotBlank
    private String apellidos;
    @NotNull
    @ManyToOne
    @JoinColumn(name="idTipoDocumento")
    private DocumentType tipoDocumento;
    @NotBlank
    private String numeroDocumento;
    @NotNull
    @ManyToOne
    @JoinColumn(name="idComportamientoPago")
    private PaymentMethod comportamientoPago;
}
