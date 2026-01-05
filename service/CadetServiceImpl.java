package com.codegnan.service;


import java.util.List;

import com.codegnan.dao.CadetDao;
import com.codegnan.dao.CadetDaoImpl;
import com.codegnan.exceptions.CadetNotFoundException;
import com.codegnan.model.Cadet;

public class CadetServiceImpl implements CadetService {

    private CadetDao dao = new CadetDaoImpl();

    @Override
    public void addCadet(Cadet cadet) {
        dao.save(cadet);
    }

    @Override
    public List<Cadet> getAllCadets() {
        return dao.findAll();
    }

    @Override
    public Cadet getCadetById(int cadetId)
            throws CadetNotFoundException {
        return dao.findById(cadetId);
    }

    @Override
    public void updateCadet(Cadet cadet)
            throws CadetNotFoundException {
        dao.update(cadet);
    }

    @Override
    public void deleteCadet(int cadetId)
            throws CadetNotFoundException {
        dao.deleteById(cadetId);
    }
}