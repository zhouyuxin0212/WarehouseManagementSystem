/*
Navicat MySQL Data Transfer

Source Server         : warehouse_management
Source Server Version : 50536
Source Host           : localhost:3306
Source Database       : warehouse_management

Target Server Type    : MYSQL
Target Server Version : 50536
File Encoding         : 65001

Date: 2026-03-13 18:28:03
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for `administrators`
-- ----------------------------
DROP TABLE IF EXISTS `administrators`;
CREATE TABLE `administrators` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `hometown` varchar(100) DEFAULT NULL,
  `birth_date` date DEFAULT NULL,
  `warehouse_id` int(11) NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`,`warehouse_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- ----------------------------
-- Records of administrators
-- ----------------------------

-- ----------------------------
-- Table structure for `products`
-- ----------------------------
DROP TABLE IF EXISTS `products`;
CREATE TABLE `products` (
  `product_id` int(11) NOT NULL DEFAULT '0',
  `product_name` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `stock_quantity` int(11) DEFAULT NULL,
  `warehouse_id` int(11) NOT NULL DEFAULT '0',
  PRIMARY KEY (`product_id`,`warehouse_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ----------------------------
-- Records of products
-- ----------------------------

-- ----------------------------
-- Table structure for `stock_in`
-- ----------------------------
DROP TABLE IF EXISTS `stock_in`;
CREATE TABLE `stock_in` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `product_id` int(11) NOT NULL DEFAULT '0',
  `quantity` int(11) DEFAULT NULL,
  `in_time` timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  `operator` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ----------------------------
-- Records of stock_in
-- ----------------------------
INSERT INTO `stock_in` VALUES ('4', '1001', '20', '2025-06-16 14:22:35', '??');
INSERT INTO `stock_in` VALUES ('5', '1001', '20', '2025-06-16 16:34:52', '??');
INSERT INTO `stock_in` VALUES ('6', '1001', '20', '2025-06-19 10:25:43', '??');
INSERT INTO `stock_in` VALUES ('7', '1002', '20', '2025-06-19 10:38:43', '??');

-- ----------------------------
-- Table structure for `stock_out`
-- ----------------------------
DROP TABLE IF EXISTS `stock_out`;
CREATE TABLE `stock_out` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `product_id` int(11) NOT NULL DEFAULT '0',
  `quantity` int(11) DEFAULT NULL,
  `out_time` timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  `operaor` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ----------------------------
-- Records of stock_out
-- ----------------------------

-- ----------------------------
-- Table structure for `warehouses`
-- ----------------------------
DROP TABLE IF EXISTS `warehouses`;
CREATE TABLE `warehouses` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `location` varchar(20) CHARACTER SET utf8 DEFAULT NULL,
  `capacity` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `current_stock` decimal(10,2) DEFAULT NULL,
  `establish_date` date DEFAULT NULL,
  `administrator_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `administrator_id` (`administrator_id`),
  CONSTRAINT `warehouses_ibfk_1` FOREIGN KEY (`administrator_id`) REFERENCES `administrators` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ----------------------------
-- Records of warehouses
-- ----------------------------
INSERT INTO `warehouses` VALUES ('15', '??1', 'nanjing', '200', null, null, null);
