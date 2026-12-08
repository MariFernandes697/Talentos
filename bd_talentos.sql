CREATE DATABASE  IF NOT EXISTS `bd_talentos` /*!40100 DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci */;
USE `bd_talentos`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: bd_talentos
-- ------------------------------------------------------
-- Server version	5.5.5-10.4.32-MariaDB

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
-- Table structure for table `candidato`
--

DROP TABLE IF EXISTS `candidato`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `candidato` (
  `id_candidato` int(11) NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) NOT NULL,
  `cpf` varchar(20) NOT NULL,
  `email` varchar(100) NOT NULL,
  `telefone` varchar(20) DEFAULT NULL,
  `data_nascimento` date DEFAULT NULL,
  `endereco` varchar(300) DEFAULT NULL,
  `curriculo` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`id_candidato`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `candidato`
--

LOCK TABLES `candidato` WRITE;
/*!40000 ALTER TABLE `candidato` DISABLE KEYS */;
INSERT INTO `candidato` VALUES (1,'Anne Ferreira','12345678901','anneferreira@gmail.com','4388921345','2006-09-25','Taboão',NULL),(2,'Marianna Fernandes','15381074905','mariannafernandes@gmail.com','43999317283','2007-09-06','Travessa Isaias','uploads\\curriculos\\1796138829754_CV - Marianna Fernandes (3).pdf'),(3,'Guilherme Oliveira','456.789.123-00','oliveiraguilherme@hotmail.com','12345234356','2000-04-04','Avenida das flores n° 230','uploads\\curriculos\\1796666553208_CARTA DE APRESENTAÇÃO.pdf'),(4,'Emilly Ferreira Zanoni','987.654.321-00','zanoniemilly@gmail.com','89767899876','2005-11-10','Rua do Jao','uploads\\curriculos\\1796666673091_triggers2.png');
/*!40000 ALTER TABLE `candidato` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `empresa`
--

DROP TABLE IF EXISTS `empresa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `empresa` (
  `id_empresa` int(11) NOT NULL AUTO_INCREMENT,
  `razao_social` varchar(150) NOT NULL,
  `cnpj` varchar(20) NOT NULL,
  `setor` varchar(50) DEFAULT NULL,
  `email_de_contato` varchar(100) NOT NULL,
  `telefone_de_contato` varchar(20) DEFAULT NULL,
  `site_empresa` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`id_empresa`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `empresa`
--

LOCK TABLES `empresa` WRITE;
/*!40000 ALTER TABLE `empresa` DISABLE KEYS */;
INSERT INTO `empresa` VALUES (1,'Klabin s.a','12340480','Celulose e Papel','klabin@klabin.com.br','2414678008','minhaklabin.com.br'),(2,'TechVision Tecnologia Ltda.','12.345.6780001-90','Tecnologia','techvision@tech.com.br','12344567856','techvision.com.br'),(3,'Arauco Brasil','23.456.789/0001-01','Florestal','araucobrasil@arauco.com.br','43522671892','auraucoBrasil.com.br'),(4,'Paraná Digital Ltda.','34.567.890/0001-12','Infraestrutura de TI','digitalpr@prdigital.com.br','1233567834','paranaDigital.com.br'),(5,'Cards Tecnologia','  00.000.000/0001-04','  Tecnologia ','cardstecnologia@cards.com.br','43666784532','https://www.cardstecnologia.com.br');
/*!40000 ALTER TABLE `empresa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `preferencia_candidato`
--

DROP TABLE IF EXISTS `preferencia_candidato`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `preferencia_candidato` (
  `id_preferencia_candidato` int(11) NOT NULL AUTO_INCREMENT,
  `modalidade` varchar(45) DEFAULT NULL,
  `setor` varchar(45) DEFAULT NULL,
  `tipo_contrato` varchar(45) DEFAULT NULL,
  `localidade` varchar(45) DEFAULT NULL,
  `id_candidato` int(11) DEFAULT NULL,
  PRIMARY KEY (`id_preferencia_candidato`),
  KEY `id_candidato_idx` (`id_candidato`),
  CONSTRAINT `fk_preferencia_candidato` FOREIGN KEY (`id_candidato`) REFERENCES `candidato` (`id_candidato`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `preferencia_candidato`
--

LOCK TABLES `preferencia_candidato` WRITE;
/*!40000 ALTER TABLE `preferencia_candidato` DISABLE KEYS */;
INSERT INTO `preferencia_candidato` VALUES (1,'Presencial','Tecnologia','Aprendiz','Curiúva - Pr',4),(2,'Híbrido','Industrial','Estágio','Telêmaco Borba - PR',4);
/*!40000 ALTER TABLE `preferencia_candidato` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `processo_seletivo`
--

DROP TABLE IF EXISTS `processo_seletivo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `processo_seletivo` (
  `id_processo_seletivo` int(11) NOT NULL AUTO_INCREMENT,
  `data_inscricao` datetime NOT NULL,
  `status` varchar(45) NOT NULL,
  `id_vaga` int(11) NOT NULL,
  PRIMARY KEY (`id_processo_seletivo`),
  KEY `id_vaga_idx` (`id_vaga`),
  CONSTRAINT `fk_processo_vaga` FOREIGN KEY (`id_vaga`) REFERENCES `vaga` (`id_vaga`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `processo_seletivo`
--

LOCK TABLES `processo_seletivo` WRITE;
/*!40000 ALTER TABLE `processo_seletivo` DISABLE KEYS */;
INSERT INTO `processo_seletivo` VALUES (1,'2026-12-07 12:32:07','Aberto',2),(2,'2026-12-07 15:07:10','Aberto',3),(3,'2026-12-07 17:38:38','Aberto',4),(4,'2026-12-08 14:58:25','Aberto',5);
/*!40000 ALTER TABLE `processo_seletivo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ps_candidato`
--

DROP TABLE IF EXISTS `ps_candidato`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ps_candidato` (
  `id_ps_candidato` int(11) NOT NULL AUTO_INCREMENT,
  `id_candidato` int(11) NOT NULL,
  `id_processo_seletivo` int(11) NOT NULL,
  PRIMARY KEY (`id_ps_candidato`),
  UNIQUE KEY `id_candidato` (`id_candidato`,`id_processo_seletivo`),
  KEY `id_processo_seletivo` (`id_processo_seletivo`),
  CONSTRAINT `ps_candidato_ibfk_1` FOREIGN KEY (`id_candidato`) REFERENCES `candidato` (`id_candidato`),
  CONSTRAINT `ps_candidato_ibfk_2` FOREIGN KEY (`id_processo_seletivo`) REFERENCES `processo_seletivo` (`id_processo_seletivo`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ps_candidato`
--

LOCK TABLES `ps_candidato` WRITE;
/*!40000 ALTER TABLE `ps_candidato` DISABLE KEYS */;
INSERT INTO `ps_candidato` VALUES (1,4,1),(2,4,2);
/*!40000 ALTER TABLE `ps_candidato` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `vaga`
--

DROP TABLE IF EXISTS `vaga`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `vaga` (
  `id_vaga` int(11) NOT NULL AUTO_INCREMENT,
  `titulo` varchar(100) NOT NULL,
  `descricao` varchar(300) NOT NULL,
  `requisitos` varchar(300) DEFAULT NULL,
  `salario` decimal(10,2) DEFAULT NULL,
  `modalidade` varchar(50) DEFAULT NULL,
  `tipo_contrato` varchar(50) DEFAULT NULL,
  `localidade` varchar(100) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `id_empresa` int(11) NOT NULL,
  `data_criacao` datetime NOT NULL,
  PRIMARY KEY (`id_vaga`),
  KEY `id_empresa_idx` (`id_empresa`),
  CONSTRAINT `fk_vaga_empresa` FOREIGN KEY (`id_empresa`) REFERENCES `empresa` (`id_empresa`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vaga`
--

LOCK TABLES `vaga` WRITE;
/*!40000 ALTER TABLE `vaga` DISABLE KEYS */;
INSERT INTO `vaga` VALUES (2,'Desenvolvedor Java Júnior','Desenvolvimento e manutenção de aplicações Java','Java, SQL, lógica de programação e Git',4500.00,'Híbrido','Contrato CLT','Telêmaco Borba - PR','Aberta',1,'2026-12-07 12:32:07'),(3,'Desenvolvedor Java Júnior','Vaga afirmativa para desenvolvedor Junior Java, atuação na construção e manutenção de APIs rest e desenvolvimento de KPIs','',3500.00,'Híbrido','Contrato CLT','Ponta Grossa','Ativa',2,'2026-12-07 15:07:10'),(4,'Desenvolvedor(a) Java','Desenvolvimento e manutenção de aplicações utilizando Java, apoio à equipe de desenvolvimento e integração com bancos de dados.','Conhecimento básico em Java, Noções de SQL e MySQL;',2500.00,'Presencial','Contrato CLT','Telêmaco Borba - PR','Ativa',2,'2026-12-07 17:38:38'),(5,'Gerente de Projetos Junior','Apoiar o planejamento, a execução e o encerramento de projetos, \ncuidando de cronogramas, escopo, custos, riscos e comunicação entre equipes e clientes.','Conhecimentos em Metodologias Ágeis, gestão de software, ferramentas de versionamento de código.',6700.00,'Presencial','Contrato CLT','Curitiba - PR','Ativa',5,'2026-12-08 14:58:25');
/*!40000 ALTER TABLE `vaga` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-08 15:49:20
