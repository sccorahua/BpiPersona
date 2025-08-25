package com.reto_tecnico.bpipersonas.service.impl;

import com.reto_tecnico.bpipersonas.dto.PaymentMethodDto;
import com.reto_tecnico.bpipersonas.entity.PaymentMethod;
import com.reto_tecnico.bpipersonas.mapper.PaymentMethodMapper;
import com.reto_tecnico.bpipersonas.repository.PaymentMethodRepository;
import com.reto_tecnico.bpipersonas.service.PaymentMethodService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PaymentMethodServiceImpl implements PaymentMethodService {

    private final PaymentMethodRepository paymentMethodRepository;
    private final PaymentMethodMapper paymentMethodMapper;


    @Override
    public List<PaymentMethodDto> list() {
        return paymentMethodRepository.findAll()
                .stream()
                .map(paymentMethodMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PaymentMethodDto createPaymentMethod(PaymentMethodDto paymentMethodDto) {
        return paymentMethodMapper.toDto(paymentMethodRepository.save(paymentMethodMapper.toEntity(paymentMethodDto)));
    }

    @Override
    public Optional<PaymentMethodDto> findPaymentMethod(Long id) {
        return paymentMethodRepository.findById(id).map(paymentMethodMapper::toDto);
    }
}
