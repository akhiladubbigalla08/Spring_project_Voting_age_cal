package com.example.votingagecal.service;

import com.example.votingagecal.entity.VEntity;
import com.example.votingagecal.repository.VRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VService {


    @Autowired  //when we want to call class or interface //saying spring to intialize instead of constrictor or parameters
    private VRepo repo;

    //before writing logic we have to store the data(all data saves in repo)
    //class is just a blueprint we have to writw logic inside method
    public VEntity storeData(VEntity v)
    {
        if(v.getAge()>=18){
            v.setEligible(true);
        }
        return repo.save(v);
    }

}
