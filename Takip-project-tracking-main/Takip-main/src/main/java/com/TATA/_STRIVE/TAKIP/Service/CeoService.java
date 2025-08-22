package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Ceo;
import com.TATA._STRIVE.TAKIP.Repository.CeoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CeoService {
    @Autowired
    private  CeoRepository ceoRepository;


    public List<Ceo> getAll()
    {
        return ceoRepository.findAll();
    }

    public Ceo create(Ceo ceo)
    {
        return ceoRepository.save(ceo);
    }


    public Ceo update(Integer ceoId, Ceo ceo)
    {
        Ceo ceo1 = ceoRepository.findById(ceoId).orElse(null);
        ceo1.setName(ceo.getName());
        ceo1.setEmail(ceo.getEmail());
        return ceoRepository.save(ceo1);
    }


    public Ceo deleteCeo(Integer ceoId)
    {
        Ceo ceo=ceoRepository.findById(ceoId).orElse(null);
        if(ceo!=null)
        {
            ceoRepository.delete(ceo);
        }
        return ceo;
    }
}
