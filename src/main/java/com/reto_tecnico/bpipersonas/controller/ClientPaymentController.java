package com.reto_tecnico.bpipersonas.controller;

import com.reto_tecnico.bpipersonas.dto.ClientDto;
import com.reto_tecnico.bpipersonas.dto.ClientPaymentDto;
import com.reto_tecnico.bpipersonas.dto.PaymentMethodDto;
import com.reto_tecnico.bpipersonas.service.ClientService;
import com.reto_tecnico.bpipersonas.service.PaymentMethodService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("api/ClientPayment")
@AllArgsConstructor
public class ClientPaymentController {

    private final ClientService clientService;
    private final PaymentMethodService paymentMethodService;

    @PostMapping
    public ResponseEntity<String> getPaymentMethodClient(@RequestBody ClientPaymentDto clientPaymentDto){
        Optional<ClientDto> clientDto = clientService.getClient(clientPaymentDto.getCodigoUnico());
        if(!clientDto.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cliente no encontrado: " +  clientDto.get().getCodigoUnico());
        }
        Optional<PaymentMethodDto> paymentMethodDto = paymentMethodService.findPaymentMethod(clientDto.get().getComportamientoPago());
        if(!paymentMethodDto.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cliente no cuenta con comportamiento de pago: " +  clientDto.get().getCodigoUnico());
        }
        return ResponseEntity.ok(paymentMethodDto.get().getDescripcionGeneral());

    }
}
