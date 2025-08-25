package com.reto_tecnico.bpipersonas.mapper;

import com.reto_tecnico.bpipersonas.dto.ClientDto;
import com.reto_tecnico.bpipersonas.entity.Client;
import com.reto_tecnico.bpipersonas.entity.DocumentType;
import com.reto_tecnico.bpipersonas.entity.PaymentMethod;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    @Mapping(target = "tipoDocumento", source = "tipoDocumento")
    @Mapping(target = "comportamientoPago", source = "comportamientoPago")
    ClientDto toDto(Client client);
    @Mapping(target = "tipoDocumento", source = "tipoDocumento")
    @Mapping(target = "comportamientoPago", source = "comportamientoPago")
    Client toEntity(ClientDto clientDtos);
    List<ClientDto> toDtoList(List<Client> clients);
    List<Client> toEntityList(List<ClientDto> clientDtos);

    // Long -> DocumentType
    default DocumentType mapDocumentType(Long tipoDocumentoId) {
        if (tipoDocumentoId == null) return null;
        DocumentType documentType = new DocumentType();
        documentType.setIdTipoDocumento(tipoDocumentoId);
        return documentType;
    }

    // DocumentType -> Long
    default Long mapDocumentType(DocumentType documentType) {
        if (documentType == null) return null;
        return documentType.getIdTipoDocumento();
    }

    // Long -> PaymentMethod
    default PaymentMethod mapPaymentMethod(Long comportamientoPagoId) {
        if (comportamientoPagoId == null) return null;
        PaymentMethod paymentMethod = new PaymentMethod();
        paymentMethod.setIdComportamientoPago(comportamientoPagoId);
        return paymentMethod;
    }

    // PaymentMethod -> Long
    default Long mapPaymentMethod(PaymentMethod paymentMethod) {
        if (paymentMethod == null) return null;
        return paymentMethod.getIdComportamientoPago();
    }
}
