package com.employee.project.service.impl;

import com.employee.project.entity.Client;
import com.employee.project.repository.ClientRepository;
import com.employee.project.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Override
    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client getClientById(Long id) {
        return clientRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client updateClient(Long id, Client client) {
     Client client1=   getClientById(id);
     client1.setClientName(client.getClientName());
     return clientRepository.save(client1);
    }

    @Override
    public void deleteClient(Long id) {
    clientRepository.deleteById(id);
    }
}
