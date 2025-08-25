package com.reto_tecnico.bpipersonas.service;

import com.reto_tecnico.bpipersonas.dto.PaymentMethodDto;
import com.reto_tecnico.bpipersonas.entity.PaymentMethod;
import com.reto_tecnico.bpipersonas.mapper.PaymentMethodMapper;
import com.reto_tecnico.bpipersonas.repository.PaymentMethodRepository;
import com.reto_tecnico.bpipersonas.service.impl.PaymentMethodServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class PaymentMethodServiceTest {

    @Mock
    private PaymentMethodRepository paymentMethodRepository;

    @Mock
    private PaymentMethodMapper paymentMethodMapper;

    @InjectMocks
    private PaymentMethodServiceImpl paymentMethodService;

    private PaymentMethod paymentMethod;
    private PaymentMethodDto paymentMethodDto;

    @BeforeEach
    void setUp() {
        paymentMethod = new PaymentMethod();
        paymentMethod.setIdComportamientoPago(1L);
        paymentMethod.setDescripcionGeneral("Efectivo");

        paymentMethodDto = new PaymentMethodDto();
        paymentMethodDto.setIdPaymentMethod(1L);
        paymentMethodDto.setDescripcionGeneral("Efectivo");
    }

    @Test
    void findAll() {
        Mockito.when(paymentMethodRepository.findAll()).thenReturn(Arrays.asList(paymentMethod));
        Mockito.when(paymentMethodMapper.toDto(paymentMethod)).thenReturn(paymentMethodDto);

        List<PaymentMethodDto> result = paymentMethodService.list();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Efectivo", result.get(0).getDescripcionGeneral());

        Mockito.verify(paymentMethodRepository, Mockito.times(1)).findAll();
        Mockito.verify(paymentMethodMapper, Mockito.times(1)).toDto(paymentMethod);
    }

    @Test
    void create() {
        Mockito.when(paymentMethodMapper.toEntity(paymentMethodDto)).thenReturn(paymentMethod);
        Mockito.when(paymentMethodRepository.save(paymentMethod)).thenReturn(paymentMethod);
        Mockito.when(paymentMethodMapper.toDto(paymentMethod)).thenReturn(paymentMethodDto);

        PaymentMethodDto result = paymentMethodService.createPaymentMethod(paymentMethodDto);

        assertNotNull(result);
        assertEquals("Efectivo", result.getDescripcionGeneral());

        Mockito.verify(paymentMethodMapper, Mockito.times(1)).toEntity(paymentMethodDto);
        Mockito.verify(paymentMethodRepository, Mockito.times(1)).save(paymentMethod);
        Mockito.verify(paymentMethodMapper, Mockito.times(1)).toDto(paymentMethod);
    }

    @Test
    void findById() {
        Mockito.when(paymentMethodRepository.findById(1L)).thenReturn(Optional.of(paymentMethod));
        Mockito.when(paymentMethodMapper.toDto(paymentMethod)).thenReturn(paymentMethodDto);

        Optional<PaymentMethodDto> result = paymentMethodService.findPaymentMethod(1L);

        assertTrue(result.isPresent());
        assertEquals("Efectivo", result.get().getDescripcionGeneral());

        Mockito.verify(paymentMethodRepository, Mockito.times(1)).findById(1L);
        Mockito.verify(paymentMethodMapper, Mockito.times(1)).toDto(paymentMethod);
    }

    @Test
    void findByIdNotFound() {
        Mockito.when(paymentMethodRepository.findById(2L)).thenReturn(Optional.empty());

        Optional<PaymentMethodDto> result = paymentMethodService.findPaymentMethod(2L);

        assertFalse(result.isPresent());
        Mockito.verify(paymentMethodRepository, Mockito.times(1)).findById(2L);
        Mockito.verify(paymentMethodMapper, Mockito.never()).toDto(Mockito.any());
    }


}
