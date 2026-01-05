package com.codegnan.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.CadetNotFoundException;
import com.codegnan.factory.ConnectionFactory;
import com.codegnan.model.Cadet;

/**
 * JDBC implementation of CadetDao
 */
public class CadetDaoImpl implements CadetDao {

    // CREATE
    @Override
    public void save(Cadet cadet) {

        String sql =
        "INSERT INTO cadet (cadet_id, batch, name, designation) VALUES (?,?,?,?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, cadet.getCadetId());
            pst.setInt(2, cadet.getBatch());
            pst.setString(3, cadet.getName());
            pst.setString(4, cadet.getDesignation());

            pst.executeUpdate();
            System.out.println("Cadet added successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    @Override
    public List<Cadet> findAll() {

        List<Cadet> list = new ArrayList<>();
        String sql = "SELECT * FROM cadet";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                list.add(new Cadet(
                        rs.getInt("cadet_id"),
                        rs.getInt("batch"),
                        rs.getString("name"),
                        rs.getString("designation")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // READ BY ID
    @Override
    public Cadet findById(int cadetId)
            throws CadetNotFoundException {

        String sql = "SELECT * FROM cadet WHERE cadet_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, cadetId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new Cadet(
                        rs.getInt("cadet_id"),
                        rs.getInt("batch"),
                        rs.getString("name"),
                        rs.getString("designation")
                );
            } else {
                throw new CadetNotFoundException(
                        "Cadet not found with ID: " + cadetId);
            }

        } catch (SQLException e) {
            throw new CadetNotFoundException(e.getMessage());
        }
    }

    // UPDATE
    @Override
    public void update(Cadet cadet)
            throws CadetNotFoundException {

        String sql =
        "UPDATE cadet SET batch=?, name=?, designation=? WHERE cadet_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, cadet.getBatch());
            pst.setString(2, cadet.getName());
            pst.setString(3, cadet.getDesignation());
            pst.setInt(4, cadet.getCadetId());

            int rows = pst.executeUpdate();
            if (rows == 0) {
                throw new CadetNotFoundException("Update failed");
            }

            System.out.println("Cadet updated successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    @Override
    public void deleteById(int cadetId)
            throws CadetNotFoundException {

        String sql = "DELETE FROM cadet WHERE cadet_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, cadetId);
            int rows = pst.executeUpdate();

            if (rows == 0) {
                throw new CadetNotFoundException("Delete failed");
            }

            System.out.println("Cadet deleted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}