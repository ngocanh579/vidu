DROP DATABASE IF EXISTS ql_thuetro;
CREATE DATABASE ql_thuetro;
USE ql_thuetro;

CREATE TABLE thanhtoan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tenthanhtoan VARCHAR(50) NOT NULL
);

INSERT INTO thanhtoan (tenthanhtoan) VALUES
('Theo tháng'),
('Theo quý'),
('Theo năm');

CREATE TABLE thuetro (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tennguoithue VARCHAR(50) NOT NULL,
    sodienthoai VARCHAR(10) NOT NULL,
    ngaythue DATE NOT NULL,
    ghichu VARCHAR(200),
    thanhtoan_id INT NOT NULL,

    FOREIGN KEY (thanhtoan_id) REFERENCES thanhtoan(id)
);