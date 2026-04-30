-- phpMyAdmin SQL Dump
-- version 6.0.0-dev+20260226.1ade4a5c22
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Apr 30, 2026 at 07:18 AM
-- Server version: 8.4.3
-- PHP Version: 8.3.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_donasi`
--

-- --------------------------------------------------------

--
-- Table structure for table `donasi`
--

CREATE TABLE `donasi` (
  `id_donasi` int NOT NULL,
  `id_user` int DEFAULT NULL,
  `id_kegiatan` int DEFAULT NULL,
  `jumlah_donasi` double NOT NULL,
  `tanggal_donasi` date DEFAULT NULL,
  `metode_pembayaran` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `donasi`
--

INSERT INTO `donasi` (`id_donasi`, `id_user`, `id_kegiatan`, `jumlah_donasi`, `tanggal_donasi`, `metode_pembayaran`) VALUES
(7, 4, 7, 10000, '2026-04-23', 'Transfer - BCA'),
(8, 4, 7, 1500000, '2026-04-23', 'Transfer - BCA'),
(9, 6, 6, 40000000, '2026-04-25', 'QRIS'),
(10, 4, 6, 60000000, '2026-04-25', 'Transfer - BCA'),
(11, 7, 8, 1000000, '2026-04-26', 'QRIS'),
(12, 4, 8, 20000, '2026-04-27', 'QRIS'),
(13, 8, 8, 500000000, '2026-04-27', 'QRIS'),
(14, 8, 8, 100, '2026-04-27', 'Transfer - BNI'),
(15, 4, 9, 10000, '2026-04-27', 'QRIS'),
(16, 4, 9, 10000, '2026-04-27', 'QRIS'),
(17, 4, 9, 5000, '2026-04-27', 'QRIS'),
(18, 4, 9, 5000, '2026-04-27', 'QRIS'),
(19, 4, 9, 5000, '2026-04-27', 'QRIS'),
(20, 4, 9, 5000, '2026-04-27', 'QRIS'),
(21, 4, 9, 1000000, '2026-04-27', 'QRIS'),
(22, 4, 9, 500000, '2026-04-27', 'QRIS'),
(23, 4, 9, 500000, '2026-04-27', 'QRIS'),
(24, 4, 9, 50000, '2026-04-27', 'Transfer - Mandiri'),
(25, 12, 9, 10000, '2026-04-27', 'QRIS'),
(26, 4, 11, 1000000, '2026-04-30', 'QRIS'),
(27, 14, 10, 1000000, '2026-04-30', 'Transfer - BCA'),
(28, 14, 10, 200000, '2026-04-30', 'QRIS'),
(29, 4, 11, 100000, '2026-04-30', 'QRIS');

-- --------------------------------------------------------

--
-- Table structure for table `kegiatan`
--

CREATE TABLE `kegiatan` (
  `id_kegiatan` int NOT NULL,
  `nama_kegiatan` varchar(255) NOT NULL,
  `deskripsi` text,
  `target_donasi` double NOT NULL,
  `tanggal_mulai` date DEFAULT NULL,
  `tanggal_selesai` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `kegiatan`
--

INSERT INTO `kegiatan` (`id_kegiatan`, `nama_kegiatan`, `deskripsi`, `target_donasi`, `tanggal_mulai`, `tanggal_selesai`) VALUES
(6, 'Banjir Sumatera', 'Ribuan keluarga terpaksa mengungsi. Mereka kedinginan dan tak punya makan!\n\nKirim Bantuan Darurat untuk Korban Banjir dan Longsor Sumatera dengan klik Donasi Sekarang', 100000000, '2026-01-01', '2026-05-01'),
(7, 'Donasi Panti Asuhan Sumawe', 'Berbagi rezeki dengan anak yatim juga akan mendatangkan kemuliaan. Terlebih dengan membahagiakan anak yatim Palestina, ada nilai keberkahan bila kita menyantuni mereka.\n\n', 1500000, '2026-02-01', '2026-02-25'),
(8, 'sedekah pangan untuk sumatera dan palestina', 'Mari jadikan sedekah kita sebagai jembatan kebaikan yang menghubungkan hati dari Indonesia hingga saudara-saudara kita di belahan dunia lainnya.Ulurkan tanganmu hari ini.Bersama, kita bisa menghadirkan harapan bagi Sumatera, dan Palestina.\nSatu sedekah darimu, bisa menjadi cahaya bagi mereka yang sedang bertahan dalam gelap.', 500000000, '2026-04-01', '2026-12-30'),
(9, 'panti jompo blitar', 'apasipopopo', 10000000, '2026-04-27', '2026-05-30'),
(10, '1 Juta Pohon untuk Hutan Indonesia', 'Relawan Nusantara mengajak sahabat untuk bersama-sama memulihkan alam di Indonesia dengan menanam kembali pohon di kawasan hutan yang terdampak. Donasimu bantu tanam kembali pohon-pohon di Indonesia', 50000000, '2026-04-30', '2026-08-30'),
(11, 'Qurban sapi untuk Aceh dan Sumatera', 'Luaskan Manfaat, Hadirkan Harapan di Tengah Bencana\nDi balik semangat Idul Adha, ada saudara-saudara kita yang masih bertahan di tengah duka.\nSedekah sahabat akan disalurkan menjadi daging kurban untuk saudara kita yan tertimpa musibah', 150000000, '2026-01-01', '2026-05-10');

-- --------------------------------------------------------

--
-- Table structure for table `roles`
--

CREATE TABLE `roles` (
  `id` int NOT NULL,
  `name` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `roles`
--

INSERT INTO `roles` (`id`, `name`) VALUES
(1, 'admin'),
(2, 'user');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id_user` int NOT NULL,
  `nama` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` varchar(50) DEFAULT 'user'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id_user`, `nama`, `email`, `password`, `role`) VALUES
(1, 'admin', 'administrator', 'admin', 'admin'),
(4, 'amin', 'amin@gmail.com', '1234', 'user'),
(5, '', '', '', 'user'),
(6, 'multo', 'multo67@gmail.com', 'hindina', 'user'),
(7, 'soleh', 'soleh@gmail.com', '54321', 'user'),
(8, 'Dila imupp', 'gusti.fadila46@gmail.com', 'dilleuw', 'user'),
(9, 'thoriq', '-', '-      ', 'user'),
(10, 'amin', 'aminroyandi@gmail.com', '-      ', 'user'),
(11, 'yomasn', 'abshdbyhsbjd', '00000', 'user'),
(12, 'kemal', 'kemalsugiar@gmail.com', '6767', 'user'),
(13, 'fandina amira kartika dewi', 'mingyu@mingyu', 'andien049', 'user'),
(14, 'hamba allah', 'unknown@gmail.com', '999999', 'user'),
(15, 'jokam mania', 'jokam@gmail.com', 'jokam354', 'user');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `donasi`
--
ALTER TABLE `donasi`
  ADD PRIMARY KEY (`id_donasi`),
  ADD KEY `id_user` (`id_user`),
  ADD KEY `id_kegiatan` (`id_kegiatan`);

--
-- Indexes for table `kegiatan`
--
ALTER TABLE `kegiatan`
  ADD PRIMARY KEY (`id_kegiatan`);

--
-- Indexes for table `roles`
--
ALTER TABLE `roles`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id_user`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `donasi`
--
ALTER TABLE `donasi`
  MODIFY `id_donasi` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=30;

--
-- AUTO_INCREMENT for table `kegiatan`
--
ALTER TABLE `kegiatan`
  MODIFY `id_kegiatan` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id_user` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `donasi`
--
ALTER TABLE `donasi`
  ADD CONSTRAINT `donasi_ibfk_1` FOREIGN KEY (`id_user`) REFERENCES `users` (`id_user`) ON DELETE CASCADE,
  ADD CONSTRAINT `donasi_ibfk_2` FOREIGN KEY (`id_kegiatan`) REFERENCES `kegiatan` (`id_kegiatan`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
