package com.codegnan.dao;


import java.util.List;

import com.codegnan.exceptions.CadetNotFoundException;
import com.codegnan.model.Cadet;

public interface CadetDao {

    void save(Cadet cadet);

    List<Cadet> findAll();

    Cadet findById(int cadetId) throws CadetNotFoundException;

    void update(Cadet cadet) throws CadetNotFoundException;

    void deleteById(int cadetId) throws CadetNotFoundException;
}