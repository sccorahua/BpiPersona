package com.reto_tecnico.bpipersonas.service;

import com.reto_tecnico.bpipersonas.dto.DocumentTypeDto;

import java.util.List;

public interface DocumentTypeService {
    List<DocumentTypeDto> list();
    DocumentTypeDto createGeneral(DocumentTypeDto documentTypeDto);
}
