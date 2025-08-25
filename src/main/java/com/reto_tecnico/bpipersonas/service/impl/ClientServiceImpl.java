package com.reto_tecnico.bpipersonas.service.impl;

import com.reto_tecnico.bpipersonas.dto.ClientDto;
import com.reto_tecnico.bpipersonas.entity.Client;
import com.reto_tecnico.bpipersonas.mapper.ClientMapper;
import com.reto_tecnico.bpipersonas.repository.ClientRepository;
import com.reto_tecnico.bpipersonas.service.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientDto createClient(ClientDto clientDto) {
        Optional<Client> optionalClient = clientRepository.findById(clientDto.getCodigoUnico());
        if(optionalClient.isPresent()){
            return clientMapper.toDto(optionalClient.get());
        }else {
            Client client = clientMapper.toEntity(clientDto);
            return clientMapper.toDto(clientRepository.save(client));
        }
    }

    @Override
    public Optional<ClientDto> getClient(String idClient) {
        return clientRepository.findById(idClient).map(clientMapper::toDto);
    }
}
