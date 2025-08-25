package com.reto_tecnico.bpipersonas.controller;

import com.reto_tecnico.bpipersonas.dto.DocumentTypeDto;
import com.reto_tecnico.bpipersonas.service.DocumentTypeService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/DocumentType")
@AllArgsConstructor
public class DocumentTypeController {

    private final DocumentTypeService documentTypeService;

    @GetMapping
    public ResponseEntity<List<DocumentTypeDto>> getAllGeneral(){
        List<DocumentTypeDto> documentTypeDtos = documentTypeService.list();
        if(documentTypeDtos.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(documentTypeDtos);
    }

    @PostMapping
    public ResponseEntity<DocumentTypeDto> createGeneral(@RequestBody DocumentTypeDto documentTypeDto){
        return ResponseEntity.ok(documentTypeService.createGeneral(documentTypeDto));
    }

}
