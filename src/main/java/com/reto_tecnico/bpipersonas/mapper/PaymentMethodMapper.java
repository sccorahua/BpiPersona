package com.reto_tecnico.bpipersonas.mapper;

import com.reto_tecnico.bpipersonas.dto.PaymentMethodDto;
import com.reto_tecnico.bpipersonas.entity.PaymentMethod;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaymentMethodMapper {
    PaymentMethodDto toDto(PaymentMethod paymentMethod);
    PaymentMethod toEntity(PaymentMethodDto documentTypeDto);
    List<PaymentMethodDto> toDtoList(List<PaymentMethod> paymentMethods);
    List<PaymentMethod> toEntityList(List<PaymentMethodDto> paymentMethodDtos);
}
