-- =====================================================================
-- 实验室设备借用管理系统 - 建表脚本
-- 用法：Navicat / MySQL 命令行里执行一次即可
-- =====================================================================

CREATE DATABASE IF NOT EXISTS `lab_equipment`
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE `lab_equipment`;

-- ---------------------------------------------------------------------
-- 用户表
-- 注意：password 存的是 BCrypt 密文（60 位左右），不是明文。
-- 默认账号 admin / 123456 由后端 DataInitializer 在首次启动时自动创建，
-- 所以这里不用手动插入，也不要把明文写进 SQL。
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `username`    VARCHAR(50)  NOT NULL                COMMENT '用户名',
    `password`    VARCHAR(100) NOT NULL                COMMENT 'BCrypt 加密后的密码',
    `role`        TINYINT      NOT NULL DEFAULT 0      COMMENT '0-学生 1-管理员',
    `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '用户表';

-- ---------------------------------------------------------------------
-- 设备表
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `equipment`;
CREATE TABLE `equipment` (
    `id`              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name`            VARCHAR(100) NOT NULL                COMMENT '设备名称',
    `total_count`     INT          NOT NULL DEFAULT 0      COMMENT '总数',
    `available_count` INT          NOT NULL DEFAULT 0      COMMENT '可用数量',
    `status`          TINYINT      NOT NULL DEFAULT 1      COMMENT '1-可借 2-已借完',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '设备表';

-- ---------------------------------------------------------------------
-- 初始设备数据（没有数据的话前端列表是空的，看不出效果）
-- ---------------------------------------------------------------------
INSERT INTO `equipment` (`name`, `total_count`, `available_count`, `status`) VALUES
('数字示波器',   5, 5, 1),
('万用表',       8, 8, 1),
('信号发生器',   3, 3, 1),
('直流电源',     4, 4, 1);
