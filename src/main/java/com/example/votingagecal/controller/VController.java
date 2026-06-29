package com.example.votingagecal.controller;

import com.example.votingagecal.entity.VEntity;
import com.example.votingagecal.service.VService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VController {

    @Autowired
    private VService ser;

    //postmapping=adding the data
    @PostMapping("/add")
    public VEntity add(@RequestBody VEntity v){
         return ser.storeData(v);
    }
}
