package com.codegnan.controller;

import com.codegnan.model.Cadet;
import com.codegnan.service.CadetService;
import com.codegnan.service.CadetServiceImpl;

public class CadetApp {

    public static void main(String[] args) {

        CadetService service = new CadetServiceImpl();

        // CREATE
        service.addCadet(new Cadet(1, 56, "Bunny", "Lieutenant"));
        service.addCadet(new Cadet(2, 56, "Tharun", "Captain"));
        service.addCadet(new Cadet(3, 56, "Goutham", "Major"));

        // READ
        System.out.println(service.getAllCadets());

        // UPDATE
        try {
            service.updateCadet(
                new Cadet(3, 57, "Goutham", "Colonel"));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // DELETE
        try {
            service.deleteCadet(2);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}