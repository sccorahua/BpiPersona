package com.reto_tecnico.bpipersonas.controller;

import com.reto_tecnico.bpipersonas.dto.PaymentMethodDto;
import com.reto_tecnico.bpipersonas.service.PaymentMethodService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/paymentMethod")
@AllArgsConstructor
public class PaymentMethodController {

    private final PaymentMethodService paymentMethodService;

    @GetMapping
    public ResponseEntity<List<PaymentMethodDto>> getAllGeneral(){
        List<PaymentMethodDto> paymentMethodDtos = paymentMethodService.list();
        if(paymentMethodDtos.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(paymentMethodDtos);
    }

    @PostMapping
    public ResponseEntity<PaymentMethodDto> createGeneral(@RequestBody PaymentMethodDto paymentMethodDto){
        return ResponseEntity.ok(paymentMethodService.createPaymentMethod(paymentMethodDto));
    }
}
