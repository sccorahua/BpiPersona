package com.reto_tecnico.bpipersonas.service;

import com.reto_tecnico.bpipersonas.dto.ClientDto;

import java.util.Optional;

public interface ClientService {
    ClientDto createClient(ClientDto clientDto);
    Optional<ClientDto> getClient(String idClient);
}
