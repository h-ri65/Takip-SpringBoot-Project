package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Ceo;
import com.TATA._STRIVE.TAKIP.Service.CeoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ceos")
public class CeoController {
    private final CeoService service;

    public CeoController(CeoService service) {
        this.service = service;
    }
    @PreAuthorize("hasRole('CEO')")
    @GetMapping
    public ResponseEntity<List<Ceo>> getAll()
    {
       return ResponseEntity.ok( service.getAll());
    }

    @PreAuthorize("hasRole('CEO')")
    @PostMapping
    public ResponseEntity<Ceo> create(@RequestBody Ceo ceo)
    {
        return ResponseEntity.ok(service.create(ceo));
    }
    @PreAuthorize("hasRole('CEO')")
    @PutMapping("/{ceoId}")
    public ResponseEntity<Ceo> update(@PathVariable Integer ceoId, @RequestBody Ceo ceo)
    {

        return ResponseEntity.ok(service.update(ceoId,ceo));
    }

    @PreAuthorize("hasRole('CEO')")
    @DeleteMapping("/{ceoId}")
    public ResponseEntity<Ceo> deleteCeo(@PathVariable Integer ceoId)
    {
        return ResponseEntity.ok(service.deleteCeo(ceoId));
    }
}
