package com.reto_tecnico.bpipersonas.service;

import com.reto_tecnico.bpipersonas.dto.DocumentTypeDto;
import com.reto_tecnico.bpipersonas.dto.PaymentMethodDto;

import java.util.List;
import java.util.Optional;

public interface PaymentMethodService {
    List<PaymentMethodDto> list();
    PaymentMethodDto createPaymentMethod(PaymentMethodDto paymentMethodDto);
    Optional<PaymentMethodDto> findPaymentMethod(Long id);
}
