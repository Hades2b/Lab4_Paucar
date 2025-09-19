package com.example.lab4_paucar.repository;

import com.example.lab4_paucar.entity.Casilla;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CasillaRepository extends CrudRepository<Casilla, Integer> {


}
