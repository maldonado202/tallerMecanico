/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author danim
 */
@Entity
public class Vehiculo implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_vehiculo;
    private String patente;
    private String modelo;
    private String marca;
    private int anio;
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
    
    
    
    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.ALL)
    private List<Reparacion> reparaciones = new ArrayList<>();

    public Vehiculo() {
    }

      
    public Vehiculo(int id_vehiculo, String patente, String modelo, String marca, int anio, Cliente cliente, List<Reparacion> reparaciones) {
            this.id_vehiculo = id_vehiculo;
            this.patente = patente;
            this.modelo = modelo;
            this.marca = marca;
            this.anio = anio;
            this.cliente = cliente;
            this.reparaciones = reparaciones;
        }

    public int getId_vehiculo() {
        return id_vehiculo;
    }

    public String getPatente() {
        return patente;
    }

    public String getModelo() {
        return modelo;
    }

    public String getMarca() {
        return marca;
    }

    public int getAnio() {
        return anio;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Reparacion> getReparaciones() {
        return reparaciones;
    }

    public void setId_vehiculo(int id_vehiculo) {
        this.id_vehiculo = id_vehiculo;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setReparaciones(List<Reparacion> reparaciones) {
        this.reparaciones = reparaciones;
    }
    
    

    
 
    
    
    
    
}
