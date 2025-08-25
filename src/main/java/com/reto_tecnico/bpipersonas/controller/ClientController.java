package com.reto_tecnico.bpipersonas.controller;

import com.reto_tecnico.bpipersonas.dto.ClientDto;
import com.reto_tecnico.bpipersonas.repository.ClientRepository;
import com.reto_tecnico.bpipersonas.service.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("api/client")
@AllArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ClientDto> findbyId(@PathVariable String id){
        return clientService.getClient(id)
                .map(clientDto -> ResponseEntity.ok(clientDto))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ClientDto> save(@RequestBody @Valid ClientDto clientDto){
        ClientDto clientDto1 = clientService.createClient(clientDto);
        return ResponseEntity.ok(clientDto1);
    }

}
