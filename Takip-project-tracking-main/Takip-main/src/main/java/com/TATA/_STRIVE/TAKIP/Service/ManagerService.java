package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Manager;
import com.TATA._STRIVE.TAKIP.Repository.ManagerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagerService {
    @Autowired
    private ManagerRepository managerRepository;

    public List<Manager> getalldetails() {
        return managerRepository.findAll();

    }

    public Manager insert(Manager manager)
    {
        return managerRepository.save(manager);

    }

    public Manager update(Integer id, Manager manager1) {
        Manager manager2=managerRepository.findById(id).orElse(null);
        manager2.setName(manager1.getName());
        manager2.setEmail(manager1.getEmail());
        return managerRepository.save(manager2);
    }

    public Manager delete(Integer id) {
        Manager manager3=managerRepository.findById(id).orElse(null);
        if(manager3!=null){
            managerRepository.delete(manager3);

        }
        return manager3;

    }
}
