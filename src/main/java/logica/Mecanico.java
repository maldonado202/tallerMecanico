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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author danim
 */
@Entity

public class Mecanico implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_mecanico;
    private String nombre;
    private String apellido;
    private String telefono;
    @OneToOne
    @JoinColumn(name = "id_usuario")//Para definir explícitamente la clave foránea en la tabla Mecanico
    //la tabla Mecanico tendrá una columna id_usuario que referencia a Usuario
    private Usuario usuario;
    
    @OneToMany(mappedBy = "mecanico", cascade = CascadeType.ALL)
    private List<Reparacion> reparaciones = new ArrayList<>();

    public Mecanico() {
        
    }

    public Mecanico(int id_mecanico, String nombre, String apellido, String telefono, Usuario usuario) {
        this.id_mecanico = id_mecanico;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.usuario = usuario;
    }

    public int getId_mecanico() {
        return id_mecanico;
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

    public Usuario getUsuario() {
        return usuario;
    }

    public void setId_mecanico(int id_mecanico) {
        this.id_mecanico = id_mecanico;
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

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    
    
    
}
