-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 21, 2026 at 10:52 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pertambangan_2410010248`
--

-- --------------------------------------------------------

--
-- Table structure for table `check_list_unit`
--

CREATE TABLE `check_list_unit` (
  `id` int(11) NOT NULL,
  `list_unit` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `check_list_unit`
--

INSERT INTO `check_list_unit` (`id`, `list_unit`) VALUES
(1, 'Kondisi mesin dan oli'),
(2, 'Tekanan ban'),
(3, 'Sistem rem'),
(4, 'Lampu dan klakson'),
(5, 'Kebersihan kabin');

-- --------------------------------------------------------

--
-- Table structure for table `hauling`
--

CREATE TABLE `hauling` (
  `id` int(11) NOT NULL,
  `loading` varchar(100) DEFAULT NULL,
  `dumping` varchar(100) DEFAULT NULL,
  `lokasi_loading` varchar(100) DEFAULT NULL,
  `lokasi_hauling` varchar(100) DEFAULT NULL,
  `waktu` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `hauling`
--

INSERT INTO `hauling` (`id`, `loading`, `dumping`, `lokasi_loading`, `lokasi_hauling`, `waktu`) VALUES
(1, 'Excavator PC-01', 'Dump Truck DT-101', 'Pit A', 'Stockpile 1', '2006-11-16 07:30:00'),
(2, 'Excavator PC-02', 'Dump Truck DT-102', 'Pit B', 'Stockpile 2', '2006-11-16 08:15:00'),
(3, 'Wheel Loader WL-01', 'Dump Truck DT-103', 'Pit A', 'Crusher', '2026-11-16 09:00:00'),
(4, 'Excavator PC-03', 'Dump Truck DT-104', 'Pit C', 'Waste Dump', '2006-11-16 10:45:00'),
(5, 'Excavator PC-04', 'Dump Truck DT-105', 'Pit B', 'Stockpile 1', '2006-11-16 13:20:00');

-- --------------------------------------------------------

--
-- Table structure for table `trouble_unit`
--

CREATE TABLE `trouble_unit` (
  `id` int(11) NOT NULL,
  `keterangan_unit` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `trouble_unit`
--

INSERT INTO `trouble_unit` (`id`, `keterangan_unit`) VALUES
(1, 'DT-101 ban belakang kiri bocor'),
(2, 'PC-102 selang hidrolik rembes'),
(3, 'DT-103 mesin overheat saat tanjakan'),
(4, 'WL-01 lampu depan mati'),
(5, 'DT-104 rem blong saat turunan');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `check_list_unit`
--
ALTER TABLE `check_list_unit`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `hauling`
--
ALTER TABLE `hauling`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `trouble_unit`
--
ALTER TABLE `trouble_unit`
  ADD PRIMARY KEY (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
