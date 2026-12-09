/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import logica.Cliente;

import logica.ControladoraLogica;
import logica.Vehiculo;

/**
 *
 * @author danim
 */
@WebServlet(name = "SvEditVehiculo", urlPatterns = {"/SvEditVehiculo"})
public class SvEditVehiculo extends HttpServlet {
ControladoraLogica controlLogica = new ControladoraLogica();
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
        int id = Integer.parseInt(request.getParameter("id"));
        Vehiculo vehi = controlLogica.traerVehiculo(id);
        HttpSession misession = request.getSession();
        misession.setAttribute("editarVehiculos", vehi);
        response.sendRedirect("editarVehiculos.jsp");
        
        
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
       
        int id = Integer.parseInt(request.getParameter("id"));
        Vehiculo vehi = (Vehiculo)request.getSession().getAttribute("editarVehiculos");
        String patente = request.getParameter("patente");
        String modelo = request.getParameter("modelo");
        String marca = request.getParameter("marca");
        int anio = Integer.parseInt(request.getParameter("anio"));
        int cliente = Integer.parseInt(request.getParameter("cliente"));
        Cliente cli = controlLogica.traerCliente(cliente);
        
        
        vehi.setPatente(patente);
        vehi.setModelo(modelo);
        vehi.setMarca(marca);
        vehi.setAnio(anio);
        vehi.setCliente(cli);
        controlLogica.editarVehiculo(vehi);
        response.sendRedirect("SvVehiculo");
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
