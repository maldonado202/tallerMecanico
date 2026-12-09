<%-- 
    Document   : reparacion
    Created on : Dec 5, 2026, 8:58:06 AM
    Author     : danim
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <meta name="description" content="">
    <meta name="author" content="">

    <title>Registro de reparaciones</title>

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
                                <h1 class="h4 text-gray-900 mb-4">Registrar reparaciones</h1>
                            </div>
                            <form class="user" action="SvReparacion" method="POST">
                                <div class="form-group row">
                                    <div class="col-sm-6 mb-1 mb-sm-0">
                                        <input type="date" class="form-control form-control-user" id="fecha" name="fecha"
                                            placeholder="Fecha(aaaa-mm-dd)">
                                    </div>
                                    <div class="col-sm-6 mb-1 mb-sm-0">
                                        <input type="text" class="form-control form-control-user" id="descripcion" name="descripcion"
                                            placeholder="Descripcion">
                                    </div>
                                    <div class="col-sm-6 mb-1 mb-sm-0">
                                        <input type="number" class="form-control form-control-user" id="costo" name="costo"
                                            placeholder="$">
                                    </div>
                                    <div class="col-sm-6 mb-1 mb-sm-0">
                                        <input type="number" class="form-control form-control-user" id="mecanico" name="mecanico"
                                            placeholder="Mecanico-Ingrese ID">
                                    </div>
                                    <div class="col-sm-6 mb-1 mb-sm-0">
                                        <input type="number" class="form-control form-control-user" id="vehiculo" name="vehiculo"
                                            placeholder="Vehiculo-Ingrese ID">
                                    </div>
                                    
                                </div>
                                
                              
                                <button class="btn btn-primary btn-user btn-block" type="submit">
                                    Crear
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
