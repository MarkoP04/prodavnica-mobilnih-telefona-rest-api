-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: localhost    Database: prodavnica
-- ------------------------------------------------------
-- Server version	9.1.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `adresa`
--

DROP TABLE IF EXISTS `adresa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `adresa` (
  `id` int NOT NULL AUTO_INCREMENT,
  `grad` varchar(255) DEFAULT NULL,
  `ulica` varchar(255) DEFAULT NULL,
  `stan` int NOT NULL,
  `postanski_br` int NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `adresa`
--

LOCK TABLES `adresa` WRITE;
/*!40000 ALTER TABLE `adresa` DISABLE KEYS */;
INSERT INTO `adresa` VALUES (3,'nmsg','mozda',5,5),(7,'ne znam','da',6,3),(8,NULL,NULL,0,0),(9,'Beograd','Nikole Tesle',52,11000),(10,'Novi Sad','Nebitna',7,3000);
/*!40000 ALTER TABLE `adresa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kupac`
--

DROP TABLE IF EXISTS `kupac`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `kupac` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `ime` varchar(255) DEFAULT NULL,
  `prezime` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `telefon` int DEFAULT NULL,
  `id_adresa` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`),
  UNIQUE KEY `username_3` (`username`),
  KEY `id_adresa` (`id_adresa`),
  KEY `username_2` (`username`),
  CONSTRAINT `kupac_ibfk_1` FOREIGN KEY (`id_adresa`) REFERENCES `adresa` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kupac`
--

LOCK TABLES `kupac` WRITE;
/*!40000 ALTER TABLE `kupac` DISABLE KEYS */;
INSERT INTO `kupac` VALUES (1,'patrik','da','Petar','Petrovic','ppt@gmail.com',65481,3),(2,'mirko','ne','Mika','Mirkovic','mmr@gmail.com',112,NULL),(4,'null','null','null','null','null',123,NULL),(5,'da','teletabis','null','null','null',123,NULL),(6,'negreujytr','null','null','null','null',123,NULL),(11,'patrikk','da','Petarr','Petrovic','ppt@gmail.com',0,7),(13,'mika','abvgd','Milos','Milosevic','mms@gmail.com',68687749,8);
/*!40000 ALTER TABLE `kupac` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `narudzbina`
--

DROP TABLE IF EXISTS `narudzbina`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `narudzbina` (
  `id` int NOT NULL AUTO_INCREMENT,
  `id_kupca` int NOT NULL,
  `status` varchar(255) NOT NULL,
  `datum` datetime(6) NOT NULL,
  `nacin_placanja` varchar(255) DEFAULT NULL,
  `status_placanja` varchar(45) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `id_kupca` (`id_kupca`),
  CONSTRAINT `narudzbina_ibfk_1` FOREIGN KEY (`id_kupca`) REFERENCES `kupac` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `narudzbina`
--

LOCK TABLES `narudzbina` WRITE;
/*!40000 ALTER TABLE `narudzbina` DISABLE KEYS */;
INSERT INTO `narudzbina` VALUES (2,1,'U_OBRADI','2025-04-28 18:04:57.874130','GOTOVINA','NEPLACENO');
/*!40000 ALTER TABLE `narudzbina` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pomocna`
--

DROP TABLE IF EXISTS `pomocna`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pomocna` (
  `id_narudzbina` int NOT NULL,
  `id_proizvod` int NOT NULL,
  `id` int NOT NULL AUTO_INCREMENT,
  `kolicina` int NOT NULL,
  `cena` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `id_narudzbina` (`id_narudzbina`,`id_proizvod`),
  KEY `id_proizvod` (`id_proizvod`),
  CONSTRAINT `pomocna_ibfk_1` FOREIGN KEY (`id_narudzbina`) REFERENCES `narudzbina` (`id`) ON UPDATE CASCADE,
  CONSTRAINT `pomocna_ibfk_2` FOREIGN KEY (`id_proizvod`) REFERENCES `proizvod` (`id`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pomocna`
--

LOCK TABLES `pomocna` WRITE;
/*!40000 ALTER TABLE `pomocna` DISABLE KEYS */;
/*!40000 ALTER TABLE `pomocna` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `proizvod`
--

DROP TABLE IF EXISTS `proizvod`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `proizvod` (
  `id` int NOT NULL AUTO_INCREMENT,
  `naziv` varchar(255) DEFAULT NULL,
  `cena` int NOT NULL,
  `na_stanju` int NOT NULL,
  `model` varchar(255) DEFAULT NULL,
  `boja` varchar(255) DEFAULT NULL,
  `dijagonala_ekrana` varchar(255) DEFAULT NULL,
  `rezolucija` varchar(255) DEFAULT NULL,
  `cpu` varchar(255) DEFAULT NULL,
  `gpu` varchar(255) DEFAULT NULL,
  `ram` int NOT NULL,
  `rom` int NOT NULL,
  `kamera_prednja` int NOT NULL,
  `kamera_zadnja` int NOT NULL,
  `baterija` int NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `proizvod`
--

LOCK TABLES `proizvod` WRITE;
/*!40000 ALTER TABLE `proizvod` DISABLE KEYS */;
INSERT INTO `proizvod` VALUES (1,'Huawei',300,3,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,0),(2,'Xiaomi',200,5,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,0);
/*!40000 ALTER TABLE `proizvod` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-06-03 10:33:48
