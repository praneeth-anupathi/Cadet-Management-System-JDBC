package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.CadetNotFoundException;
import com.codegnan.model.Cadet;

public interface CadetService {

    void addCadet(Cadet cadet);

    List<Cadet> getAllCadets();

    Cadet getCadetById(int cadetId)
            throws CadetNotFoundException;

    void updateCadet(Cadet cadet)
            throws CadetNotFoundException;

    void deleteCadet(int cadetId)
            throws CadetNotFoundException;
}