package com.employee.project.controller;

import com.employee.project.entity.Client;
import com.employee.project.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/client")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping("/createClient")
    public Client createClient(@RequestBody Client client){
        return clientService.createClient(client);
    }

    @GetMapping("/getClientById/{id}")
    public  Client getClientById(@PathVariable Long id){
        return clientService.getClientById(id);
    }

    @GetMapping("/getAllClients")
    public List<Client> getAllClients(){
        return clientService.getAllClients();
    }

    @PutMapping("/updateClient")
    public Client updateClient(@PathVariable Long id,@RequestBody Client client){
        return clientService.updateClient(id, client);
    }

    @DeleteMapping("/deleteClient")
    public void deleteClient(@PathVariable Long id){
        clientService.deleteClient(id);
    }

}
