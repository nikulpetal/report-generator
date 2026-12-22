CREATE DATABASE  IF NOT EXISTS `reports_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `reports_db`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: reports_db
-- ------------------------------------------------------
-- Server version	8.0.46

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
-- Table structure for table `data_sources`
--

DROP TABLE IF EXISTS `data_sources`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `data_sources` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `database_name` varchar(255) DEFAULT NULL,
  `host` varchar(255) DEFAULT NULL,
  `is_active` bit(1) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `password` varchar(255) DEFAULT NULL,
  `port` int DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `username` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKt0iilh92rrenxon5pa1n8528y` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `data_sources`
--

LOCK TABLES `data_sources` WRITE;
/*!40000 ALTER TABLE `data_sources` DISABLE KEYS */;
/*!40000 ALTER TABLE `data_sources` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `report_logs`
--

DROP TABLE IF EXISTS `report_logs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `report_logs` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `action` varchar(255) DEFAULT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `details` text,
  `message` varchar(255) DEFAULT NULL,
  `report_id` bigint DEFAULT NULL,
  `user_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKk8d54n7npa0odltxtia4songc` (`report_id`),
  KEY `FK5f3ocm1h6o73x20h9063edmns` (`user_id`),
  CONSTRAINT `FK5f3ocm1h6o73x20h9063edmns` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  CONSTRAINT `FKk8d54n7npa0odltxtia4songc` FOREIGN KEY (`report_id`) REFERENCES `reports` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `report_logs`
--

LOCK TABLES `report_logs` WRITE;
/*!40000 ALTER TABLE `report_logs` DISABLE KEYS */;
INSERT INTO `report_logs` VALUES (5,'GENERATED','2026-12-20 11:33:01.016861',NULL,'Report generated successfully',5,1),(6,'GENERATED','2026-12-20 15:17:32.183391',NULL,'Report generated successfully',6,1),(7,'GENERATED','2026-12-20 15:34:22.601984',NULL,'Report generated successfully',7,1),(8,'GENERATED','2026-12-20 15:35:19.420905',NULL,'Report generated successfully',8,1),(12,'FAILED','2026-12-20 20:22:42.482912',NULL,'Email failed: Failed messages: org.eclipse.angus.mail.smtp.SMTPSendFailedException: [EOF]',8,1),(15,'GENERATED','2026-12-20 20:43:22.594726',NULL,'Report generated successfully',9,1),(16,'FAILED','2026-12-20 20:43:33.972346',NULL,'Email failed: Authentication failed',9,1),(17,'FAILED','2026-12-20 20:43:58.210528',NULL,'Email failed: Authentication failed',9,1),(18,'FAILED','2026-12-20 20:44:00.226741',NULL,'Email failed: Authentication failed',9,1),(21,'SENT','2026-12-20 21:29:24.806345',NULL,'Scheduled email to nikulpetal@gmail.com',5,1),(22,'SENT','2026-12-20 21:29:31.197056',NULL,'Scheduled email to nikulpetal@gmail.com',5,1),(23,'SENT','2026-12-22 11:56:37.829634',NULL,'Scheduled email to nikulpetal@gmail.com',5,1),(24,'GENERATED','2026-12-22 11:57:40.123797',NULL,'Report generated successfully',10,1),(25,'SENT','2026-12-22 11:58:03.103205',NULL,'Emailed to nikulpetal@gmail.com',10,1),(26,'GENERATED','2026-12-22 11:59:01.668629',NULL,'Report generated successfully',11,1);
/*!40000 ALTER TABLE `report_logs` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `report_schedules`
--

DROP TABLE IF EXISTS `report_schedules`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `report_schedules` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `day_of_month` int DEFAULT NULL,
  `day_of_week` varchar(255) DEFAULT NULL,
  `email_body` text,
  `email_subject` varchar(255) DEFAULT NULL,
  `frequency` varchar(255) DEFAULT NULL,
  `is_active` bit(1) DEFAULT NULL,
  `last_run_at` datetime(6) DEFAULT NULL,
  `next_run_at` datetime(6) DEFAULT NULL,
  `recipients` varchar(255) DEFAULT NULL,
  `send_email` bit(1) DEFAULT NULL,
  `time` varchar(255) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `report_id` bigint DEFAULT NULL,
  `user_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK5q82ybp4b7xr7fslrii68lqrx` (`report_id`),
  KEY `FKe6sw809i73cve3ccp9tdse7vv` (`user_id`),
  CONSTRAINT `FK5q82ybp4b7xr7fslrii68lqrx` FOREIGN KEY (`report_id`) REFERENCES `reports` (`id`),
  CONSTRAINT `FKe6sw809i73cve3ccp9tdse7vv` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `report_schedules`
--

LOCK TABLES `report_schedules` WRITE;
/*!40000 ALTER TABLE `report_schedules` DISABLE KEYS */;
INSERT INTO `report_schedules` VALUES (1,'2026-12-20 21:27:31.948163',NULL,NULL,NULL,'Scheduled: Users Report','WEEKLY',_binary '','2026-12-20 21:29:16.245312','2026-12-27 21:29:16.245312','nikulpetal@gmail.com',_binary '',NULL,NULL,5,1),(2,'2026-12-20 21:27:46.232522',NULL,NULL,NULL,'Scheduled: Users Report','DAILY',_binary '','2026-12-22 11:56:28.426594','2026-12-23 11:56:28.426594','nikulpetal@gmail.com',_binary '',NULL,NULL,5,1);
/*!40000 ALTER TABLE `report_schedules` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `report_templates`
--

DROP TABLE IF EXISTS `report_templates`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `report_templates` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `columns` text,
  `created_at` datetime(6) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `filters` text,
  `format` varchar(255) DEFAULT NULL,
  `is_active` bit(1) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `query` text,
  `updated_at` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `report_templates`
--

LOCK TABLES `report_templates` WRITE;
/*!40000 ALTER TABLE `report_templates` DISABLE KEYS */;
/*!40000 ALTER TABLE `report_templates` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `reports`
--

DROP TABLE IF EXISTS `reports`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `reports` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `file_format` varchar(255) DEFAULT NULL,
  `file_path` varchar(255) DEFAULT NULL,
  `file_size` bigint DEFAULT NULL,
  `generated_at` datetime(6) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `parameters` text,
  `status` varchar(255) DEFAULT NULL,
  `template_id` bigint DEFAULT NULL,
  `user_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKgtymfkc0pylg2icyekitarmlg` (`template_id`),
  KEY `FK2o32rer9hfweeylg7x8ut8rj2` (`user_id`),
  CONSTRAINT `FK2o32rer9hfweeylg7x8ut8rj2` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  CONSTRAINT `FKgtymfkc0pylg2icyekitarmlg` FOREIGN KEY (`template_id`) REFERENCES `report_templates` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reports`
--

LOCK TABLES `reports` WRITE;
/*!40000 ALTER TABLE `reports` DISABLE KEYS */;
INSERT INTO `reports` VALUES (5,'2026-12-20 11:33:00.983884','Users report','CSV','generated-reports\\Users_Report_20261220_113301.csv',93,'2026-12-20 11:33:01.006867','Users Report',NULL,'COMPLETED',NULL,1),(6,'2026-12-20 15:17:31.093230','Users report','PDF','generated-reports\\Users_Report_20261220_151731.pdf',1110,'2026-12-20 15:17:32.139419','Users Report',NULL,'COMPLETED',NULL,1),(7,'2026-12-20 15:34:22.039157','Users report','PDF','generated-reports\\Users_Report_20261220_153422.pdf',983,'2026-12-20 15:34:22.557329','Users Report',NULL,'COMPLETED',NULL,1),(8,'2026-12-20 15:35:19.350702','Users report','PDF','generated-reports\\nikul_20261220_153519.pdf',1053,'2026-12-20 15:35:19.409911','nikul',NULL,'COMPLETED',NULL,1),(9,'2026-12-20 20:43:22.004926','Users report','PDF','generated-reports\\nik_20261220_204322.pdf',1046,'2026-12-20 20:43:22.536250','nik',NULL,'COMPLETED',NULL,1),(10,'2026-12-22 11:57:39.738098','Users report','PDF','generated-reports\\college_20261222_115739.pdf',1013,'2026-12-22 11:57:40.113803','college',NULL,'COMPLETED',NULL,1),(11,'2026-12-22 11:58:59.028969','Users report','EXCEL','generated-reports\\n_20261222_115859.xlsx',3583,'2026-12-22 11:59:01.648641','n',NULL,'COMPLETED',NULL,1);
/*!40000 ALTER TABLE `reports` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `first_name` varchar(255) DEFAULT NULL,
  `is_active` bit(1) DEFAULT NULL,
  `last_name` varchar(255) DEFAULT NULL,
  `password` varchar(255) NOT NULL,
  `role` varchar(255) DEFAULT NULL,
  `username` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK6dotkott2kjsp8vw4d0m25fb7` (`email`),
  UNIQUE KEY `UKr43af9ap4edm43mmtq01oddj6` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-12-20 10:29:16.910323','nikulpetal@gmail.com','patel',_binary '','nikul','$2a$10$xhZn8EXzX0Dh2iE02JCNO.dtBEwX1.fv9tVlGpE0pZVRzRHDA3Y1K','USER','@nikul');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-22 17:50:43
