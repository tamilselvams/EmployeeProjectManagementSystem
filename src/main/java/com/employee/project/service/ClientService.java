package com.employee.project.service;

import com.employee.project.entity.Client;

import java.util.List;

public interface ClientService {

    Client createClient(Client client);
    Client getClientById(Long id);
    List<Client> getAllClients();
    Client updateClient(Long id,Client client);
    void deleteClient(Long id);

}
