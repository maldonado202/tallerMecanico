/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author danim
 */
@Entity
public class Reparacion implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_reparacion;
    private Date fecha;
    private String descripcion;
    private int costo;
    @ManyToOne
    @JoinColumn(name = "id_mecanico")
    private Mecanico mecanico;
    
    @ManyToOne
    @JoinColumn(name = "id_vehiculo")
    private Vehiculo vehiculo;
    
    

    public Reparacion() {
    }

    public Reparacion(int id_reparacion, Date fecha, String descripcion, int costo, Mecanico mecanico, Vehiculo vehiculo) {
        this.id_reparacion = id_reparacion;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.costo = costo;
        this.mecanico = mecanico;
        this.vehiculo = vehiculo;
        
    }

    

    public int getId_reparacion() {
        return id_reparacion;
    }

    public Date getFecha() {
        return fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCosto() {
        return costo;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    
    
    

    public void setId_reparacion(int id_reparacion) {
        this.id_reparacion = id_reparacion;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }

    public void setMecanico(Mecanico mecanico) {
        this.mecanico = mecanico;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

   
    
    
    
    
    
    
    
    
}


