package com.example.votingagecal.repository;

import com.example.votingagecal.entity.VEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface VRepo extends JpaRepository<VEntity,Integer> {

}
