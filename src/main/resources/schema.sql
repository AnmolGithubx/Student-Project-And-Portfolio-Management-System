CREATE TABLE IF NOT EXISTS admin_table (
    admin_username VARCHAR(50) NOT NULL,
    admin_password VARCHAR(225) NOT NULL,
    PRIMARY KEY (admin_username)
);

CREATE TABLE IF NOT EXISTS faculty_table (
    fac_id INTEGER NOT NULL AUTO_INCREMENT,
    fac_name VARCHAR(50) NOT NULL,
    fac_gender VARCHAR(20) NOT NULL,
    fac_department VARCHAR(50) NOT NULL,
    fac_dob VARCHAR(20) NOT NULL,
    fac_location VARCHAR(50) NOT NULL,
    fac_email VARCHAR(50) NOT NULL UNIQUE,
    fac_password VARCHAR(225) NOT NULL,
    fac_contact VARCHAR(20) NOT NULL UNIQUE,
    fac_status VARCHAR(50) NOT NULL,
    PRIMARY KEY (fac_id)
);

CREATE TABLE IF NOT EXISTS student_table (
    stu_id INTEGER NOT NULL AUTO_INCREMENT,
    stu_name VARCHAR(50) NOT NULL,
    stu_gender VARCHAR(20) NOT NULL,
    stu_department VARCHAR(50) NOT NULL,
    stu_dob VARCHAR(20) NOT NULL,
    stu_location VARCHAR(50) NOT NULL,
    stu_email VARCHAR(50) NOT NULL UNIQUE,
    stu_password VARCHAR(225) NOT NULL,
    stu_contact VARCHAR(20) NOT NULL UNIQUE,
    stu_status VARCHAR(50) NOT NULL,
    PRIMARY KEY (stu_id)
);
