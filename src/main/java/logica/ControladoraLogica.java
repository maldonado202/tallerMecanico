/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import persistencia.controladoraPersistencia;

/**
 *
 * @author danim
 */
public class ControladoraLogica {
    controladoraPersistencia controlPersis = new controladoraPersistencia();

    public List<Usuario> getUsuarios() {
        return controlPersis.getUsuarios();
    }

    public void crearUsuario(String nombre, String contraseña, String rol) {
        Usuario usu = new Usuario();
        
        usu.setNombre_usuario(nombre);
        usu.setContrasenia(contraseña);
        usu.setRol(rol);
        controlPersis.crearUsuario(usu);
    }

    public boolean comprobarIngreso(String usuario, String contraseña) {
        //busco el usuario en la base de datos
        boolean ingreso = false;
        List<Usuario>listaUsuarios = new ArrayList<Usuario>();
        listaUsuarios = controlPersis.getUsuarios();
        
        for (Usuario usu : listaUsuarios) {
        if (usu.getNombre_usuario().equals(usuario) && usu.getContrasenia().equals(contraseña)) {
            ingreso = true;
            break;
        }
    }

     return ingreso;
    }

    public List<Mecanico> getMecanicos() {
        return controlPersis.getMecanicos();
    }

    public void crearMecanico(String nombre, String apellido, String telefono) {
        Mecanico mec = new Mecanico();
        mec.setNombre(nombre);
        mec.setApellido(apellido);
        mec.setTelefono(telefono);
        controlPersis.crearMecanico(mec);
    }

    public void eliminarMecanico(int id) {
        controlPersis.eliminarMecanico(id);
    }

    public Mecanico traerMecanico(int id) {
        return controlPersis.traerMecanico(id);
    }

    public void editarMecanico(Mecanico mec) {
        controlPersis.editarMecanico(mec);
    }

    public void crearCliente(int dni, String nombre, String apellido, String telefono, String direccion) {
        Cliente clien = new Cliente();
        clien.setDni(dni);
        clien.setNombre(nombre);
        clien.setApellido(apellido);
        clien.setTelefono(telefono);
        clien.setDireccion(direccion);
        controlPersis.crearCliente(clien);
    }

    public List<Cliente> getClientes() {
        return controlPersis.getClientes();
    }

    public void eliminarCliente(int id) {
        controlPersis.eliminarCliente(id);
    }

    public Cliente traerCliente(int id) {
        return controlPersis.traerCliente(id);
    }

    public void editarCliente(Cliente clien) {
        controlPersis.editarCliente(clien);
    }

    public List<Vehiculo> getVehiculos() {
        return controlPersis.getVehiculos();
    }

    public void crearVehiculo(String patente, String modelo, String marca, int anio, int cliente) {
        Cliente cli = controlPersis.traerCliente(cliente);
        Vehiculo vehi = new Vehiculo();
        vehi.setPatente(patente);
        vehi.setModelo(modelo);
        vehi.setMarca(marca);
        vehi.setAnio(anio);
        vehi.setCliente(cli);
        controlPersis.crearVehiculo(vehi);
    }

    public void eliminarVehiculo(int id) {
        controlPersis.eliminarVehiculo(id);
    }

   

    public void editarVehiculo(Vehiculo vehi) {
        
        controlPersis.editarVehiculo(vehi);
    }

    public Vehiculo traerVehiculo(int id) {
        
         return controlPersis.traerVehiculo(id);
    }

    public void crearReparacion(Date fecha, String descripcion, int costo, int mecanico, int vehiculo) {
        Reparacion reparacion = new Reparacion();
        Mecanico mec = controlPersis.traerMecanico(mecanico);
        Vehiculo vehi = controlPersis.traerVehiculo(vehiculo);
        reparacion.setFecha(fecha);
        reparacion.setDescripcion(descripcion);
        reparacion.setCosto(costo);
        reparacion.setMecanico(mec);
        reparacion.setVehiculo(vehi);
        controlPersis.crearReparacion(reparacion);
    }

    public List<Reparacion> getReparaciones() {
        return controlPersis.getReparaciones();
    }

   

    

  

   

   

   

    

    

   

   

    
}
