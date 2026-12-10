-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: Dec 10, 2026 at 08:18 PM
-- Server version: 8.4.7
-- PHP Version: 8.3.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `taller`
--

-- --------------------------------------------------------

--
-- Table structure for table `cliente`
--

DROP TABLE IF EXISTS `cliente`;
CREATE TABLE IF NOT EXISTS `cliente` (
  `ID_CLIENTE` int NOT NULL AUTO_INCREMENT,
  `APELLIDO` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `DIRECCION` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `DNI` int DEFAULT NULL,
  `NOMBRE` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `TELEFONO` varchar(20) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  PRIMARY KEY (`ID_CLIENTE`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Dumping data for table `cliente`
--

INSERT INTO `cliente` (`ID_CLIENTE`, `APELLIDO`, `DIRECCION`, `DNI`, `NOMBRE`, `TELEFONO`) VALUES
(1, 'Kennedy', 'Monteluna 44', 55444333, 'Alan', '3455332211'),
(4, 'Merne', 'Figueroa Alcorta y Callao', 33666222, 'Emilia', '011456789');

-- --------------------------------------------------------

--
-- Table structure for table `mecanico`
--

DROP TABLE IF EXISTS `mecanico`;
CREATE TABLE IF NOT EXISTS `mecanico` (
  `ID_MECANICO` int NOT NULL AUTO_INCREMENT,
  `APELLIDO` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `NOMBRE` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `TELEFONO` varchar(15) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  PRIMARY KEY (`ID_MECANICO`)
) ENGINE=MyISAM AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Dumping data for table `mecanico`
--

INSERT INTO `mecanico` (`ID_MECANICO`, `APELLIDO`, `NOMBRE`, `TELEFONO`) VALUES
(7, 'Hernandez', 'Alberto', '3434512899');

-- --------------------------------------------------------

--
-- Table structure for table `reparacion`
--

DROP TABLE IF EXISTS `reparacion`;
CREATE TABLE IF NOT EXISTS `reparacion` (
  `ID_REPARACION` int NOT NULL AUTO_INCREMENT,
  `COSTO` int DEFAULT NULL,
  `DESCRIPCION` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `FECHA` date DEFAULT NULL,
  `id_mecanico` int DEFAULT NULL,
  `id_vehiculo` int DEFAULT NULL,
  PRIMARY KEY (`ID_REPARACION`),
  KEY `FK_REPARACION_id_vehiculo` (`id_vehiculo`),
  KEY `FK_REPARACION_id_mecanico` (`id_mecanico`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Dumping data for table `reparacion`
--

INSERT INTO `reparacion` (`ID_REPARACION`, `COSTO`, `DESCRIPCION`, `FECHA`, `id_mecanico`, `id_vehiculo`) VALUES
(3, 30000, 'Cambio buges de parrilla', '2026-12-09', 7, 2),
(4, 20000, 'Cambio de vieletas', '2026-12-09', 7, 2);

-- --------------------------------------------------------

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
CREATE TABLE IF NOT EXISTS `usuario` (
  `ID_USUARIO` int NOT NULL AUTO_INCREMENT,
  `CONTRASENIA` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `NOMBRE_USUARIO` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  PRIMARY KEY (`ID_USUARIO`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Dumping data for table `usuario`
--

INSERT INTO `usuario` (`ID_USUARIO`, `CONTRASENIA`, `NOMBRE_USUARIO`) VALUES
(1, '123', 'Daniel'),
(2, '123', 'Lucia'),
(4, '123', 'Jaimito');

-- --------------------------------------------------------

--
-- Table structure for table `vehiculo`
--

DROP TABLE IF EXISTS `vehiculo`;
CREATE TABLE IF NOT EXISTS `vehiculo` (
  `ID_VEHICULO` int NOT NULL AUTO_INCREMENT,
  `ANIO` int DEFAULT NULL,
  `MARCA` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `MODELO` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `PATENTE` varchar(255) COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `cliente_id` int DEFAULT NULL,
  PRIMARY KEY (`ID_VEHICULO`),
  KEY `FK_VEHICULO_cliente_id` (`cliente_id`)
) ENGINE=MyISAM AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Dumping data for table `vehiculo`
--

INSERT INTO `vehiculo` (`ID_VEHICULO`, `ANIO`, `MARCA`, `MODELO`, `PATENTE`, `cliente_id`) VALUES
(2, 2020, 'Toyota', 'Supra', 'af500ka', 1);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
