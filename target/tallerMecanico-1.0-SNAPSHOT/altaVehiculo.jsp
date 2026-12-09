<%-- 
    Document   : altaVehiculo
    Created on : Dec 2, 2026, 7:29:10 PM
    Author     : danim
--%>

<%@page import="java.util.List"%>
<%@page import="logica.Cliente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
  
<head>

    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <meta name="description" content="">
    <meta name="author" content="">

    <title>Registrar vehiculo</title>

    <!-- Custom fonts for this template-->
    
    <link
        href="https://fonts.googleapis.com/css?family=Nunito:200,200i,300,300i,400,400i,600,600i,700,700i,800,800i,900,900i"
        rel="stylesheet">

    <!-- Custom styles for this template-->
    <link href="css/sb-admin-2.min.css" rel="stylesheet">

</head>

<body class="bg-gradient-primary">

    <div class="container">

        <div class="card o-hidden border-0 shadow-lg my-5">
            <div class="card-body">
                <!-- Nested Row within Card Body -->
                <div class="row">
                    <div class="d-none d-lg-block bg-register-image"></div>
                    <div>
                        <div>
                            <div class="text-center">
                                <h1 class="h4 text-gray-900 mb-4">Registrar</h1>
                            </div>
                            
            <form class="user" action="SvVehiculo" method="POST">
                <div class="form-group row">
                    <div class="col-sm-6 mb-1 mb-sm-0">
                     <input type="text" class="form-control form-control-user" id="patente" name="patente"
                        placeholder="Patente" required>
                    </div>
                <div class="col-sm-6 mb-1 mb-sm-0">
                    <input type="text" class="form-control form-control-user" id="modelo" name="modelo"
                        placeholder="Modelo" required>
                </div>
                <div class="col-sm-6 mb-1 mb-sm-0">
                    <input type="text" class="form-control form-control-user" id="marca" name="marca"
                        placeholder="Marca" required>
                </div>
                <div class="col-sm-6 mb-1 mb-sm-0">
                    <input type="number" class="form-control form-control-user" id="anio" name="anio"
                        placeholder="Año" required>
                </div>
                <div class="col-sm-6 mb-1 mb-sm-0">
                    <input type="number" class="form-control form-control-user" id="cliente" name="cliente"
                        placeholder="Cliente - Ingrese ID" required>
                </div>
        
                </div>

            <button class="btn btn-primary btn-user btn-block" type="submit">
                Registrar
            </button>
</form>
                                
                            
                        </div>
                    </div>
                </div>
            </div>
        </div>

    </div>

    <!-- Bootstrap core JavaScript-->
    <script src="vendor/jquery/jquery.min.js"></script>
    <script src="vendor/bootstrap/js/bootstrap.bundle.min.js"></script>

    <!-- Core plugin JavaScript-->
    <script src="vendor/jquery-easing/jquery.easing.min.js"></script>

    <!-- Custom scripts for all pages-->
    <script src="js/sb-admin-2.min.js"></script>
</html>
