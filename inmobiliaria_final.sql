-- MariaDB dump 10.19  Distrib 10.4.32-MariaDB, for Win64 (AMD64)
--
-- Host: localhost    Database: inmobiliaria_final
-- ------------------------------------------------------
-- Server version	10.4.32-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `inmobiliaria_final`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `inmobiliaria_final` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `inmobiliaria_final`;

--
-- Table structure for table `consulta`
--

DROP TABLE IF EXISTS `consulta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `consulta` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `email` varchar(100) NOT NULL,
  `fecha` datetime(6) NOT NULL,
  `mensaje` varchar(1000) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `respondida` bit(1) NOT NULL,
  `propiedad_id` bigint(20) DEFAULT NULL,
  `usuario_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKnv3toiolxnl8v3e7cluka1gxb` (`propiedad_id`),
  KEY `FKpe2osbn1dt0kdfxtb0fqyklkj` (`usuario_id`),
  CONSTRAINT `FKnv3toiolxnl8v3e7cluka1gxb` FOREIGN KEY (`propiedad_id`) REFERENCES `propiedad` (`id`),
  CONSTRAINT `FKpe2osbn1dt0kdfxtb0fqyklkj` FOREIGN KEY (`usuario_id`) REFERENCES `usuario` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `consulta`
--

LOCK TABLES `consulta` WRITE;
/*!40000 ALTER TABLE `consulta` DISABLE KEYS */;
INSERT INTO `consulta` VALUES (1,'lucia.fernandez@ejemplo.com','2026-12-09 21:12:58.000000','Hola, ¿se puede visitar el sábado a la mañana?','Lucía Fernández','\0',12,3),(2,'lucia.fernandez@ejemplo.com','2026-12-09 21:12:58.000000','¿El alquiler incluye las expensas?','Lucía Fernández','',5,3),(3,'martin.gomez@ejemplo.com','2026-12-09 21:12:58.000000','Quisiera tasar mi departamento en Caballito.','Martín Gómez','\0',NULL,NULL),(4,'juan@gmail.com','2026-12-11 23:23:07.000000','dsgasdg','juan','\0',11,8);
/*!40000 ALTER TABLE `consulta` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `propiedad`
--

DROP TABLE IF EXISTS `propiedad`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `propiedad` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `ambientes` int(11) DEFAULT NULL,
  `descripcion` varchar(2000) DEFAULT NULL,
  `direccion` varchar(150) NOT NULL,
  `disponible` bit(1) NOT NULL,
  `metros_cuadrados` int(11) DEFAULT NULL,
  `moneda` enum('ARS','USD') NOT NULL,
  `operacion` enum('ALQUILER','VENTA') NOT NULL,
  `precio` decimal(15,2) NOT NULL,
  `tipo` enum('CASA','DEPARTAMENTO','LOCAL','PH','TERRENO') NOT NULL,
  `foto` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `CONSTRAINT_1` CHECK (`ambientes` >= 1)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `propiedad`
--

LOCK TABLES `propiedad` WRITE;
/*!40000 ALTER TABLE `propiedad` DISABLE KEYS */;
INSERT INTO `propiedad` VALUES (1,NULL,'Terreno en barrio abierto, con todos los servicios.','Ruta 8 km 52, Pilar','',900,'USD','VENTA',30000.00,'TERRENO','terreno1.jpg'),(2,NULL,'Local a la calle con vidriera, ideal para comercio.','Corrientes 2100, CABA','',60,'ARS','ALQUILER',900000.00,'LOCAL','local1.jpg'),(3,5,'Casa amplia a tres cuadras de la estación.','Manuela Pedraza 2340, Núñez','',210,'ARS','ALQUILER',1500000.00,'CASA','1797098065993.jpg'),(4,3,'PH al frente con terraza propia y parrilla.','Gurruchaga 1680, Palermo','',75,'USD','VENTA',98000.00,'PH','ph1.jpg'),(5,2,'Departamento con balcón, cerca del subte.','Av. Santa Fe 3150 4°C, Palermo','',45,'ARS','ALQUILER',820000.00,'DEPARTAMENTO','1797097995460.jpg'),(6,NULL,'Local en esquina con mucho movimiento.','Carlos Villate 1569, Olivos','',90,'USD','VENTA',220000.00,'LOCAL','1797097615823.jpg'),(7,2,'Departamento luminoso, apto mascotas.','Av. Federico Lacroze 2350 3°B, Colegiales','',48,'ARS','ALQUILER',749999.99,'DEPARTAMENTO','1797097519675.jpg'),(8,4,'PH reciclado a nuevo.','Conde 950, Colegiales','\0',95,'USD','VENTA',120000.00,'PH','ph2.jpg'),(9,NULL,'Lote en barrio cerrado con seguridad.','Los Aromos 230, Pilar','',1200,'USD','VENTA',45000.00,'TERRENO','terreno2.jpg'),(10,3,'Vista abierta y balcón corrido.','Av. Cabildo 3200 8°A, Núñez','',82,'ARS','ALQUILER',800000.00,'DEPARTAMENTO','depto2.jpg'),(11,3,'Departamento al frente, a metros de la avenida.','Av. Santa Fe 1820 2°A, Recoleta','',70,'USD','VENTA',175000.00,'DEPARTAMENTO','1797097364374.jpg'),(12,4,'Casa con jardín, parrilla y cochera para dos autos.','Sucre 2850, Belgrano','',180,'USD','VENTA',255000.00,'PH','1797097187998.jpg');
/*!40000 ALTER TABLE `propiedad` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `usuario` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `activo` bit(1) NOT NULL,
  `password` varchar(255) NOT NULL,
  `rol` enum('ADMIN','AGENTE','CLIENTE') NOT NULL,
  `username` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK863n1y3x0jalatoir4325ehal` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'','$2a$10$G59lEdDOLwD82T7h.3FPE.ehmInSCS0OUteM2zttjv0nBA.ci.USe','ADMIN','admin'),(2,'','$2a$10$dKO.L/Kmk6iP3IsCvquqG.tyAL2YYrQe6Qum.J7kLgIvGFSw2q01a','AGENTE','agente'),(3,'','$2a$10$Rgr5yxsuAeLRLRIMs.IAkOf/V8.z1OCHt0K1FVbQbBXhZLeVKhdYq','CLIENTE','cliente'),(4,'\0','$2a$10$jKfGF9R0feG2VkRdt8DwF.d6OUsQ9XfgOdQj1/mzpQPWp0Btgqxa2','AGENTE','agente2'),(5,'','$2a$10$noyCQ6jz8DKPZ8RBQDPXUepts88QIgjSPJnds7.D3zOKG5cslebW.','CLIENTE','lucia'),(6,'\0','$2a$10$kXhBY8OyJQXS0lw4mlBCTunYcNw2ECJZJ/3vanlnx4onsH10WIqUO','CLIENTE','martin'),(7,'','$2a$10$/vu5qBhEFSlt95ZaeknnLuW6.0xbWE7ydSl8CJDZW5wzM23qQxExC','CLIENTE','ignacio'),(8,'','$2a$10$c3K1Wr7haqvZaRB4LGs1LuNjGkFsQCUeGXmsP.sdQq0J/vVmbsjRu','CLIENTE','ignacio1');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-13 22:35:35
