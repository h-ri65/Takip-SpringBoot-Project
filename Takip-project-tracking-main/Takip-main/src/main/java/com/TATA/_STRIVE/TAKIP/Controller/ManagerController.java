package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Manager;
import com.TATA._STRIVE.TAKIP.Service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manager")
public class ManagerController {
    @Autowired
    private ManagerService managerService;

    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @GetMapping
    public ResponseEntity<List<Manager>> getalldetails()
    {

        return ResponseEntity.ok(managerService.getalldetails());
    }

    @PreAuthorize("hasRole('CEO')")
    @PostMapping
    public ResponseEntity<Manager> insert(@RequestBody Manager manager){
        return ResponseEntity.ok(managerService.insert(manager));
    }
    @PreAuthorize("hasRole('CEO')")
    @PutMapping("{managerId}")
    public ResponseEntity<Manager> update(@PathVariable Integer managerId ,@RequestBody Manager manager)
    {
        return ResponseEntity.ok(managerService.update(managerId,manager));
    }
    @PreAuthorize("hasRole('CEO')")
    @DeleteMapping("{managerId}")
    public ResponseEntity<Manager> delete(@PathVariable Integer managerId){
        return ResponseEntity.ok(managerService.delete(managerId));
    }


}
