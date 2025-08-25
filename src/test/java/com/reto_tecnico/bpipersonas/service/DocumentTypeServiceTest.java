package com.reto_tecnico.bpipersonas.service;

import com.reto_tecnico.bpipersonas.dto.DocumentTypeDto;
import com.reto_tecnico.bpipersonas.entity.DocumentType;
import com.reto_tecnico.bpipersonas.mapper.DocumentTypeMapper;
import com.reto_tecnico.bpipersonas.repository.DocumentTypeRepository;
import com.reto_tecnico.bpipersonas.service.impl.DocumentTypeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class DocumentTypeServiceTest {

    @Mock
    private DocumentTypeRepository documentTypeRepository;

    @Mock
    private DocumentTypeMapper documentTypeMapper;

    @InjectMocks
    private DocumentTypeServiceImpl documentTypeService;

    private DocumentType documentType;
    private DocumentTypeDto documentTypeDto;

    @BeforeEach
    public void setUp() {
        documentType = new DocumentType();
        documentType.setIdTipoDocumento(1L);
        documentType.setDescripcionGeneral("DNI");

        documentTypeDto = new DocumentTypeDto();
        documentTypeDto.setIdTipoDocumento(1L);
        documentTypeDto.setDescripcionGeneral("DNI");
    }

    @Test
    void listAll() {
        Mockito.when(documentTypeRepository.findAll()).thenReturn(Arrays.asList(documentType));
        Mockito.when(documentTypeMapper.toDto(documentType)).thenReturn(documentTypeDto);

        List<DocumentTypeDto> documentTypeDtos = documentTypeService.list();

        assertNotNull(documentTypeDtos);
        assertEquals(1, documentTypeDtos.size());
        assertEquals("DNI", documentTypeDtos.get(0).getDescripcionGeneral());

        Mockito.verify(documentTypeRepository, Mockito.times(1)).findAll();
        Mockito.verify(documentTypeMapper, Mockito.times(1)).toDto(documentType);
    }

    @Test
    void create() {
        Mockito.when(documentTypeMapper.toEntity(documentTypeDto)).thenReturn(documentType);
        Mockito.when(documentTypeRepository.save(documentType)).thenReturn(documentType);
        Mockito.when(documentTypeMapper.toDto(documentType)).thenReturn(documentTypeDto);

        DocumentTypeDto documentTypeDto1 = documentTypeService.createGeneral(documentTypeDto);

        assertNotNull(documentTypeDto1);
        assertEquals("DNI", documentTypeDto1.getDescripcionGeneral());

        Mockito.verify(documentTypeMapper, Mockito.times(1)).toEntity(documentTypeDto);
        Mockito.verify(documentTypeRepository, Mockito.times(1)).save(documentType);
        Mockito.verify(documentTypeMapper, Mockito.times(1)).toDto(documentType);
    }
}
