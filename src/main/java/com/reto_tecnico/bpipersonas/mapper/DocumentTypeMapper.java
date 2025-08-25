package com.reto_tecnico.bpipersonas.mapper;

import com.reto_tecnico.bpipersonas.dto.DocumentTypeDto;
import com.reto_tecnico.bpipersonas.entity.DocumentType;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DocumentTypeMapper {
    DocumentTypeDto toDto(DocumentType documentType);
    DocumentType toEntity(DocumentTypeDto documentTypeDto);
    List<DocumentTypeDto> toDtoList(List<DocumentType> documentTypes);
    List<DocumentType> toEntityList(List<DocumentTypeDto> documentTypeDtos);
}
