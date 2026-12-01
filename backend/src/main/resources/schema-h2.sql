-- H2 内存数据库建表脚本（本地验证用，Linux/Windows 通用）
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `username`    VARCHAR(50)  NOT NULL,
    `password`    VARCHAR(100) NOT NULL,
    `role`        TINYINT      NOT NULL DEFAULT 0,
    `create_time` TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

DROP TABLE IF EXISTS `equipment`;
CREATE TABLE `equipment` (
    `id`              BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `name`            VARCHAR(100) NOT NULL,
    `total_count`     INT          NOT NULL DEFAULT 0,
    `available_count` INT          NOT NULL DEFAULT 0,
    `status`          TINYINT      NOT NULL DEFAULT 1
);

INSERT INTO `equipment` (`name`, `total_count`, `available_count`, `status`) VALUES
('数字示波器', 5, 5, 1),
('万用表', 8, 8, 1),
('信号发生器', 3, 3, 1),
('直流电源', 4, 4, 1);
