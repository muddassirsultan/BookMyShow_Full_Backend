package com.cfs.bms.repository;

import com.cfs.bms.model.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre,Long> {
   List<Theatre> findByCity(String city);

}
