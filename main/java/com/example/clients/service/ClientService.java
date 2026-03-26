package com.example.clients.service;

import com.example.clients.model.Client;

import java.util.List;

public interface ClientService {
    List<Client> getAllClients();
    Client createClient(Client client);
    Client updateClient(Client client);
    void deleteClient(Long clientId);
}
