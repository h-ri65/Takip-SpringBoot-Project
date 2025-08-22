package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Client;
import com.TATA._STRIVE.TAKIP.Service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/client")
public class ClientController {
    @Autowired
    private  ClientService service;

    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @GetMapping
    public ResponseEntity<List<Client>> getAll()
    {
        return ResponseEntity.ok(service.getAll());
    }
    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @GetMapping("/{clientId}")
    public Client getById(@PathVariable Integer clientId)
    {
        return service.getById(clientId);
    }
    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @PostMapping
    public Client create(@RequestBody Client client)
    {
        return service.save(client);
    }
    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @PutMapping("/{clientId}")
    public Client update(@PathVariable Integer clientId, @RequestBody Client client)
    {
        return service.update(clientId,client);
    }
    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id)
    {
        service.delete(id);
    }
}
