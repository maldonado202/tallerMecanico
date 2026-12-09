/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.util.List;
import logica.Cliente;
import logica.Mecanico;
import logica.Reparacion;
import logica.Usuario;
import logica.Vehiculo;
import persistencia.exceptions.NonexistentEntityException;

/**
 *
 * @author danim
 */
public class controladoraPersistencia {
    UsuarioJpaController usuJpa = new UsuarioJpaController();
    ClienteJpaController clienteJpa = new ClienteJpaController();
    MecanicoJpaController mecanicoJpa = new MecanicoJpaController();
    ReparacionJpaController reparacionJpa = new ReparacionJpaController();
    VehiculoJpaController vehiculoJpa = new VehiculoJpaController();

    public controladoraPersistencia() {
    }
    

    public List<Usuario> getUsuarios() {
        return usuJpa.findUsuarioEntities();
        
    }

    public void crearUsuario(Usuario usu) {
        usuJpa.create(usu);
    }

    public List<Mecanico> getMecanicos() {
        return mecanicoJpa.findMecanicoEntities();
    }

    public void crearMecanico(Mecanico mec) {
        mecanicoJpa.create(mec);
    }

    public void eliminarMecanico(int id) {
        try {
            mecanicoJpa.destroy(id);
        } catch (NonexistentEntityException ex) {
            System.getLogger(controladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public Mecanico traerMecanico(int id) {
        return mecanicoJpa.findMecanico(id);
    }

    public void editarMecanico(Mecanico mec) {
        try {
            mecanicoJpa.edit(mec);
        } catch (Exception ex) {
            System.getLogger(controladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void crearCliente(Cliente clien) {
        clienteJpa.create(clien);
    }

    public List<Cliente> getClientes() {
        return clienteJpa.findClienteEntities();
    }

    public void eliminarCliente(int id) {
        try {
            clienteJpa.destroy(id);
        } catch (NonexistentEntityException ex) {
            System.getLogger(controladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public Cliente traerCliente(int id) {
       return clienteJpa.findCliente(id);
    }

    public void editarCliente(Cliente clien) {
        try {
            clienteJpa.edit(clien);
        } catch (Exception ex) {
            System.getLogger(controladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculoJpa.findVehiculoEntities();
    }

    public void crearVehiculo(Vehiculo vehi) {
        vehiculoJpa.create(vehi);
    }

    public void eliminarVehiculo(int id) {
        try {
            vehiculoJpa.destroy(id);
        } catch (NonexistentEntityException ex) {
            System.getLogger(controladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    

    public void editarVehiculo(Vehiculo vehi) {
        try {
            vehiculoJpa.edit(vehi);
        } catch (Exception ex) {
            System.getLogger(controladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public Vehiculo traerVehiculo(int id) {
        
        return vehiculoJpa.findVehiculo(id);
    }

   

    public void crearReparacion(Reparacion reparacion) {
        reparacionJpa.create(reparacion);
    }

    public List<Reparacion> getReparaciones() {
        return reparacionJpa.findReparacionEntities();
    }

   

    

    

   
    
    
}
