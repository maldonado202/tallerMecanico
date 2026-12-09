<%-- 
    Document   : verReparacion
    Created on : Dec 6, 2026, 6:21:21 PM
    Author     : danim
--%>

<%@page import="java.util.List"%>
<%@page import="logica.Reparacion"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@include file = "components/header.jsp" %>
<%@include file = "components/bodyprimeraparte.jsp" %>
<h1>Reparaciones</h1>



<!-- Begin Page Content -->
                <div class="container-fluid">

                    <!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Tables</h1>
                    <p class="mb-4">DataTables is a third party plugin that is used to generate the demo table below.
                        For more information about DataTables, please visit the <a target="_blank"
                            href="https://datatables.net">official DataTables documentation</a>.</p>

                    <!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">DataTables Example</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>Id</th>
                                            <th>Fecha</th>
                                            <th>Descripcion</th>
                                            <th>Costo</th>
                                            <th>Mecanico</th>
                                            <th>Vehiculo</th>
                                            
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>Id</th>
                                            <th>Fecha</th>
                                            <th>Descripcion</th>
                                            <th>Costo</th>
                                            <th>Mecanico</th>
                                            <th>Vehiculo</th>
                                            
                                        </tr>
                                    </tfoot>
                                    <!-- Traigo la lista  correspondiente y desde la 
                                           request que seria la solicitud que envia el servlet al jsp
                                           traiga la sesion y el atributo que guardamos en el servlet.
                                           Y hago un casteo para convertir lo que trae en una lista
                                    
                                    -->
                                    <% 
                                     List<Reparacion> listaReparaciones = (List)request.getSession().getAttribute("listaReparaciones");
                                    
                                    %>
                                    <tbody>
                                        <% for ( Reparacion rep : listaReparaciones) { %>
                                        <tr>
                                            <td><%=rep.getId_reparacion()%></td>
                                            <td><%=rep.getFecha()%></td>
                                            <td><%=rep.getDescripcion()%></td>
                                            <td><%=rep.getCosto()%></td>
                                            <td><%=rep.getMecanico().getId_mecanico()%></td>
                                            <td><%=rep.getVehiculo().getId_vehiculo()%></td>
                                            
                                                
                                            
                                        </tr>
                                        <%}%>
                                        </tbody>
                                </table>
                            </div>
                        </div>
                    </div>

                </div>
                <!-- /.container-fluid -->

                
            <!-- End of Main Content -->



<%@include file = "components/bodyfinal.jsp" %>