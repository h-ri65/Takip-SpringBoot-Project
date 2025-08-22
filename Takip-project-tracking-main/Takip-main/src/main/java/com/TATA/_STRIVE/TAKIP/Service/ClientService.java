package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Client;
import com.TATA._STRIVE.TAKIP.Repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service

public class ClientService
{
    @Autowired
    private ClientRepository clientRepository;



    public List<Client> getAll()
    {
        return clientRepository.findAll();
    }

    public Client getById(Integer clientId)
    {
        return clientRepository.findById(clientId).orElse(null);
    }

    public Client save(Client client)
    {
        return clientRepository.save(client);
    }

    public Client delete(Integer clientId)
    {
        Client client=clientRepository.findById( clientId).orElse(null);
        if(client!=null)
        {
            clientRepository.deleteById(clientId);
        }
        return client;
    }

    public Client update(Integer clientId, Client client)
    {
        Client client1=clientRepository.findById(clientId).orElse(null);
        client1.setName(client.getName());
        client1.setEmail(client.getEmail());
        return clientRepository.save(client1);
    }
}

