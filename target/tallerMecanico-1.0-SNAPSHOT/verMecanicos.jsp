<%-- 
    Document   : verMecanicos
    Created on : Nov 19, 2026, 8:26:54 PM
    Author     : danim
--%>

<%@page import="logica.Mecanico"%>
<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file = "components/header.jsp" %>
<%@include file = "components/bodyprimeraparte.jsp" %>
<h1>Mecanicos</h1>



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
                                            <th>Nombre</th>
                                            <th>Apellido</th>
                                            <th>Telefono</th>
                                            <th style="width: 210px">Accion</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>Id</th>
                                            <th>Nombre</th>
                                            <th>Apellido</th>
                                            <th>Telefono</th>
                                            <th style="width: 210px">Accion</th>
                                        </tr>
                                    </tfoot>
                                    <!-- Traigo la lista  correspondiente y desde la 
                                           request que seria la solicitud que envia el servlet al jsp
                                           traiga la sesion y el atributo que guardamos en el servlet.
                                           Y hago un casteo para convertir lo que trae en una lista
                                    
                                    -->
                                    <% 
                                     List<Mecanico> listaMecanicos = (List)request.getSession().getAttribute("listamecanicos");
                                    
                                    %>
                                    <tbody>
                                        <% for ( Mecanico mec : listaMecanicos) { %>
                                        <tr>
                                            <td><%=mec.getId_mecanico()%></td>
                                            <td><%=mec.getNombre()%></td>
                                            <td><%=mec.getApellido()%></td>
                                            <td><%=mec.getTelefono()%></td>
                                            <td style="display: flex;width: 230px">
                                                <form name="eliminar" action="SvElimMecanicos" method="POST">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red;margin-right: 5px">
                                                        <i class="fas fa-trash-alt"></i> Eliminar   
                                                    </button>
                                                    <input type="hidden" name="id" value="<%=mec.getId_mecanico()%>"><!-- para mandar el codigo al Sv -->                                                     
                                                    
                                                </form>
                                                <form name="editar" action="SvEditMecanicos" method="GET">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="margin-right: 5px">
                                                        <i class="fas fa-pencil-alt"></i> Editar   
                                                    </button>
                                                    <input type="hidden" name="id" value="<%=mec.getId_mecanico()%>"><!-- para mandar el codigo al Sv -->                                                     
                                                    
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