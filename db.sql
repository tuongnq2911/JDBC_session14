CREATE DATABASE session14;
USE session14;

CREATE TABLE students
(
    id   INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    age  INT
);

CREATE TABLE accounts
(
    id      INT PRIMARY KEY AUTO_INCREMENT,
    balance DECIMAL NOT NULL
);

CREATE TABLE orders
(
    id           INT PRIMARY KEY AUTO_INCREMENT,
    customer_id  INT,
    total_amount DECIMAL,
    product_id   INT NOT NULL,
    quantity     INT
);

CREATE TABLE products
(
    id           INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(50),
    stock        INT
);

CREATE TABLE employees
(
    id   INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50)
);

CREATE TABLE projects
(
    id           INT PRIMARY KEY AUTO_INCREMENT,
    project_name VARCHAR(50)
);

CREATE TABLE employee_projects
(
    employee_id INT,
    project_id  INT,
    PRIMARY KEY (employee_id, project_id),
    FOREIGN KEY (employee_id) REFERENCES employees (id),
    FOREIGN KEY (project_id) REFERENCES projects (id)
);

DELIMITER $$
CREATE PROCEDURE add_students(
    IN p_student_name VARCHAR(50),
    IN p_student_age INT
)
BEGIN
    INSERT INTO students(name, age) VALUE (p_student_name, p_student_age);
end $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE update_student(
    IN p_id INT,
    IN p_student_name VARCHAR(50),
    IN p_student_age INT
)
BEGIN
    UPDATE students
    SET name = p_student_name,
        age  = p_student_age
    WHERE id = p_id;
end $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE delete_students_by_age(IN p_student_age INT)
BEGIN
    DELETE FROM students WHERE age = p_student_age;
end $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE transfer_funds(
    IN p_id_from INT,
    IN p_id_to INT,
    IN p_amount DECIMAL,
    OUT p_result VARCHAR(50)
)
BEGIN
    declare count_id_from INT;
    declare count_id_to INT;
    declare balance_from DECIMAL;
    SELECT count(id) INTO count_id_from FROM accounts WHERE id = p_id_from;

    SELECT balance INTO balance_from FROM accounts WHERE id = p_id_from;

    IF count_id_from = 0 THEN
        SET p_result = 'Không tìm thấy người gửi!';
    ELSEIF count_id_to = 0 THEN
        SET p_result = 'Không tìm thấy người nhận';
    ELSEIF balance_from - p_amount < 0 THEN
        SET p_result = 'Người gửi không đủ tiền!';
    ELSE
        UPDATE accounts SET balance = balance - p_amount WHERE id = p_id_from;
        UPDATE accounts SET balance = balance + p_amount WHERE id = p_id_to;
        SET p_result = 'Chuyển tiền thành công!';
    END IF;
end $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE place_order(
    IN p_customer_id INT,
    IN p_total_amount DECIMAL,
    IN p_product_id INT,
    IN p_quantity INT,
    OUT p_result VARCHAR(50)
)
BEGIN
    DECLARE available_stock INT;
    -- Kiểm tra số lượng hàng tồn kho
    SELECT stock INTO available_stock FROM products WHERE id = p_product_id;
    IF available_stock IS NULL THEN
        SET p_result = 'Sản phẩm không tồn tại';
    ELSEIF available_stock < p_quantity THEN
        SET p_result = 'Không đủ hàng trong kho';
    ELSE
        -- Thực hiện orders hàng
        INSERT INTO orders(customer_id, total_amount, product_id, quantity)
            VALUE (p_customer_id, p_total_amount, p_product_id, p_quantity);
        -- Cập nhật số lượng hàng tồn kho
        UPDATE products SET stock = stock - p_quantity WHERE id = p_product_id;
        SET p_result = 'Đặt hàng thành công';
    end if;
end $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE getProductById(IN p_id INT)
BEGIN
    SELECT * FROM products WHERE id = p_id;
end $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE saveStockProduct(
    IN p_product_id INT,
    IN p_stock INT
)
BEGIN
    UPDATE products SET stock = p_stock WHERE id = p_product_id;
end $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE assign_employee_to_project(
    IN p_employee_id INT,
    IN p_project_id INT,
    OUT p_result VARCHAR(500)
)
BEGIN
    DECLARE employee_exists INT;
    DECLARE project_exists INT;
    -- Kiêm tra nhân viên có tồn tại hay không
    SELECT COUNT(id) INTO employee_exists FROM employees WHERE id = p_employee_id;
    -- Kiểm tra xem dự án có tồn tại hay không
    SELECT COUNT(id) INTO project_exists FROM projects WHERE id = p_project_id;
    IF employee_exists = 0 THEN
        SET p_result = 'Không tồn tại nhân viên!';
    ELSEIF project_exists = 0 THEN
        SET p_result = 'Không tồn tại dự án!';
    ELSE
        -- Gán nhân viên vào dự án
        INSERT INTO employee_projects (employee_id, project_id)
        VALUES (p_employee_id,p_project_id);
        SET p_result = 'Đã gán nhân viên vào dự án thành công!';
    end if ;
end $$
DELIMITER ;
