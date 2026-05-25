package com.techstore.backend.service;

import com.techstore.backend.dto.ClientDTO;
import com.techstore.backend.entity.Client;
import com.techstore.backend.exception.ResourceNotFoundException;
import com.techstore.backend.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    private ClientDTO toDTO(Client c) {
        return ClientDTO.builder()
                .id(c.getId())
                .firstName(c.getFirstName())
                .lastName(c.getLastName())
                .documentNumber(c.getDocumentNumber())
                .documentType(c.getDocumentType())
                .phone(c.getPhone())
                .clientType(c.getClientType())
                .status(c.getStatus())
                .build();
    }

    public List<ClientDTO> getAll() {
        return clientRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ClientDTO getById(Long id) {
        Client c = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id: " + id));
        return toDTO(c);
    }

    public ClientDTO save(ClientDTO dto) {
        Client client = Client.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .documentNumber(dto.getDocumentNumber())
                .documentType(dto.getDocumentType())
                .phone(dto.getPhone())
                .clientType(dto.getClientType())
                .status(dto.getStatus())
                .build();
        return toDTO(clientRepository.save(client));
    }

    public ClientDTO update(Long id, ClientDTO dto) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id: " + id));
        client.setFirstName(dto.getFirstName());
        client.setLastName(dto.getLastName());
        client.setDocumentNumber(dto.getDocumentNumber());
        client.setDocumentType(dto.getDocumentType());
        client.setPhone(dto.getPhone());
        client.setClientType(dto.getClientType());
        client.setStatus(dto.getStatus());
        return toDTO(clientRepository.save(client));
    }

    public void delete(Long id) {
        clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id: " + id));
        clientRepository.deleteById(id);
    }
}