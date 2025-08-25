package com.reto_tecnico.bpipersonas.service;

import com.reto_tecnico.bpipersonas.dto.ClientDto;
import com.reto_tecnico.bpipersonas.entity.Client;
import com.reto_tecnico.bpipersonas.mapper.ClientMapper;
import com.reto_tecnico.bpipersonas.repository.ClientRepository;
import com.reto_tecnico.bpipersonas.service.impl.ClientServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private ClientMapper clientMapper;

    @InjectMocks
    private ClientServiceImpl clientService;

    private Client client;
    private ClientDto clientDto;

    @BeforeEach
    public void setUp() {
        client = new Client();
        client.setCodigoUnico("ABCD123456");

        clientDto = new ClientDto();
        clientDto.setCodigoUnico("ABCD123456");
    }

    @Test
    void createClient_exists() {
        Mockito.when(clientRepository.findById(client.getCodigoUnico())).thenReturn(Optional.of(client));
        Mockito.when(clientMapper.toDto(client)).thenReturn(clientDto);

        ClientDto clientDto1 = clientService.createClient(clientDto);

        assertNotNull(clientDto1);
        assertEquals(clientDto.getCodigoUnico(), clientDto1.getCodigoUnico());

        Mockito.verify(clientRepository, Mockito.times(1)).findById(client.getCodigoUnico());
        Mockito.verify(clientRepository, Mockito.never()).save(Mockito.any());
    }

    @Test
    void createClient_not_exists() {
        Mockito.when(clientRepository.findById(clientDto.getCodigoUnico())).thenReturn(Optional.empty());
        Mockito.when(clientMapper.toEntity(clientDto)).thenReturn(client);
        Mockito.when(clientRepository.save(client)).thenReturn(client);
        Mockito.when(clientMapper.toDto(client)).thenReturn(clientDto);

        ClientDto clientDto1 = clientService.createClient(clientDto);

        assertNotNull(clientDto1);
        assertEquals(clientDto.getCodigoUnico(), clientDto1.getCodigoUnico());

        Mockito.verify(clientRepository, Mockito.times(1)).findById(clientDto.getCodigoUnico());
        Mockito.verify(clientRepository, Mockito.times(1)).save(client);
    }
}
