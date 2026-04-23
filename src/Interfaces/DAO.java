/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interfaces;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author FISEI-LB2
 */
public class DAO {

    public void insertEstudentDao(Estudiante est) {
        try {
            Conexion cn = new Conexion();
            Connection cc = cn.conectar();
            String sql = "insert into estudiantes values(?,?,?,?,?)";
            PreparedStatement psd = cc.prepareStatement(sql);
            psd.setString(1, est.getEstCedula());
            psd.setString(2, est.getEstNombre());
            psd.setString(3, est.getEstApellido());
            psd.setString(4, est.getEstDireccion());
            psd.setString(5, est.getEstTelefono());
            int res = psd.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Se inserto correctamente");
                //selectEstudent();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    public List<Estudiante> selectStudentDao() {
        try {
            List<Estudiante> lista = new ArrayList();
            Conexion cn = new Conexion();
            Connection cc = cn.conectar();
            String sql = "select * from estudiantes";
            Statement psd = cc.createStatement();
            ResultSet rs = psd.executeQuery(sql);
            while (rs.next()) {
                /*registros[0] = rs.getString("estCedula");
                registros[1] = rs.getString("estNombre");
                registros[2] = rs.getString("estApellido");
                registros[3] = rs.getString("estDireccion");
                registros[4] = rs.getString("estTelefono");
                model.addRow(registros);*/
                Estudiante est = new Estudiante(rs.getString("estCedula"),
                        rs.getString("estNombre"),
                        rs.getString("estApellido"),
                        rs.getString("estDireccion"),
                        rs.getString("estTelefono"));
                lista.add(est);
            }
            return lista;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
        return null;
    }

    public void deleteEstudentDao(String cedula) {
        try {
            Conexion cn = new Conexion();
            Connection cc = cn.conectar();
            String sql = "delete from estudiantes where estCedula = ?";
            PreparedStatement psd = cc.prepareStatement(sql);
            psd.setString(1, cedula);
            int res = psd.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Se borro correctamente");
                selectStudentDao();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    public void updateEstudentDao(Estudiante est) {
        try {
            Conexion cn = new Conexion();
            Connection cc = cn.conectar();
            String sql = "UPDATE estudiantes SET estNombre = ?, "
                    + "estApellido = ?, estDireccion = ?, "
                    + "estTelefono = ? WHERE estCedula = ?";
            PreparedStatement psd = cc.prepareStatement(sql);
            psd.setString(1, est.getEstNombre());
            psd.setString(2, est.getEstApellido());
            psd.setString(3, est.getEstDireccion());
            psd.setString(4, est.getEstTelefono());
            psd.setString(5, est.getEstCedula());
            int res = psd.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Se actualizo correctamente");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }

    }

}
