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
import jakarta.persistence.OneToMany;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author danim
 */

@Entity
public class Cliente implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_cliente;
    private int dni;
    private String nombre;
    private String apellido;
    private String telefono;
    private String direccion;
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    //en la entidad Vehiculo hay que tener un atributo llamado exactamente cliente
    //cascade = CascadeType.ALL, si guardo o elimino un cliente sus vehiculos se eliminan
    //atributo que contiene la lista de vehiculos
    private List<Vehiculo> vehiculos = new ArrayList<>();
    

    public Cliente() {
    }

    public Cliente(int id_cliente, int dni, String nombre, String apellido, String telefono, String direccion, List<Vehiculo> vehiculos) {
        this.id_cliente = id_cliente;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.direccion = direccion;
        this.vehiculos = vehiculos;
    }

    

    public int getId_cliente() {
        return id_cliente;
    }

    public int getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }
    

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setVehiculos(List<Vehiculo> vehiculos) {
        this.vehiculos = vehiculos;
    }
    
    
    
}
