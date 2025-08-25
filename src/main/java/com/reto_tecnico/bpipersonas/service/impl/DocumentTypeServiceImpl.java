package com.reto_tecnico.bpipersonas.service.impl;

import com.reto_tecnico.bpipersonas.dto.DocumentTypeDto;
import com.reto_tecnico.bpipersonas.mapper.DocumentTypeMapper;
import com.reto_tecnico.bpipersonas.repository.DocumentTypeRepository;
import com.reto_tecnico.bpipersonas.service.DocumentTypeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class DocumentTypeServiceImpl implements DocumentTypeService {

    private final DocumentTypeRepository documentTypeRepository;
    private final DocumentTypeMapper documentTypeMapper;

    @Override
    public List<DocumentTypeDto> list() {
        return documentTypeRepository.findAll()
                .stream()
                //.map(general -> new GeneralDto(general.getId(), general.getDescripcionGeneral()))
                .map(documentTypeMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public DocumentTypeDto createGeneral(DocumentTypeDto documentTypeDto) {
         return documentTypeMapper.toDto(documentTypeRepository.save(documentTypeMapper.toEntity(documentTypeDto)));
    }
}
