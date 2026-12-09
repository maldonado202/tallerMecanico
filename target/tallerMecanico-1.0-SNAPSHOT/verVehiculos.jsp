<%-- 
    Document   : verVehiculos
    Created on : Dec 3, 2026, 7:53:14 PM
    Author     : danim
--%>

<%@page import="logica.Vehiculo"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@include file = "components/header.jsp"%>
<%@include file = "components/bodyprimeraparte.jsp" %>
<h1>Vehiculos</h1>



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
                                            <th>Id vehiculo</th>
                                            <th>Patente</th>
                                            <th>Modelo</th>
                                            <th>Marca</th>
                                            <th>Año</th>
                                            <th>Cliente</th>
                                            <th style="width: 210px">Accion</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>Id vehiculo</th>
                                            <th>Patente</th>
                                            <th>Modelo</th>
                                            <th>Marca</th>
                                            <th>Año</th>
                                            <th>Cliente</th>
                                            <th style="width: 210px">Accion</th>
                                        </tr>
                                    </tfoot>
                                    <!-- Traigo la lista  correspondiente y desde la 
                                           request que seria la solicitud que envia el servlet al jsp
                                           traiga la sesion y el atributo que guardamos en el servlet.
                                           Y hago un casteo para convertir lo que trae en una lista
                                    
                                    -->
                                    <% 
                                     List<Vehiculo>listaVehiculos = (List)request.getSession().getAttribute("listaVehiculos");
                                    
                                    %>
                                    <tbody>
                                        <% for(Vehiculo vehi : listaVehiculos ) {  %>
                                        <tr>
                                            <td><%=vehi.getId_vehiculo()%></td>
                                            <td><%=vehi.getPatente()%></td>
                                            <td><%=vehi.getModelo()%></td>
                                            <td><%=vehi.getMarca()%></td>
                                            <td><%=vehi.getAnio()%></td>
                                            <td><%=vehi.getCliente().getId_cliente()%></td>
                                            <td style="display: flex;width: 230px">
                                                <form name="eliminar" action="SvElimVehiculo" method="POST">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red;margin-right: 5px">
                                                        <i class="fas fa-trash-alt"></i> Eliminar   
                                                    </button>
                                                    <input type="hidden" name="id" value="<%=vehi.getId_vehiculo()%>"><!-- para mandar el codigo al Sv -->                                                     
                                                    
                                                </form>
                                                <form name="editar" action="SvEditVehiculo" method="GET">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="margin-right: 5px">
                                                        <i class="fas fa-pencil-alt"></i> Editar   
                                                    </button>
                                                    <input type="hidden" name="id" value="<%=vehi.getId_vehiculo()%>"><!-- para mandar el codigo al Sv -->                                                     
                                                    
                                                </form>
                                            </td>
                                            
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
