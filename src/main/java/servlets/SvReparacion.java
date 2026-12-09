/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import logica.ControladoraLogica;
import logica.Reparacion;


/**
 *
 * @author danim
 */
@WebServlet(name = "SvReparacion", urlPatterns = {"/SvReparacion"})
public class SvReparacion extends HttpServlet {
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
        List<Reparacion> listaReparaciones = controlLogica.getReparaciones();
        HttpSession misession = request.getSession();
        misession.setAttribute("listaReparaciones", listaReparaciones);
        response.sendRedirect("verReparacion.jsp");
        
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
        
        Date fecha=null;
        try {
            //processRequest(request, response);
             fecha = new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("fecha"));
        } catch (ParseException ex) {
            System.getLogger(SvReparacion.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        String descripcion = request.getParameter("descripcion");
        int costo = Integer.parseInt(request.getParameter("costo"));
        int mecanico = Integer.parseInt(request.getParameter("mecanico"));
        int vehiculo = Integer.parseInt(request.getParameter("vehiculo"));
        controlLogica.crearReparacion(fecha,descripcion,costo,mecanico,vehiculo);
        response.sendRedirect("altaReparacion.jsp");
        
        
        
        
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
