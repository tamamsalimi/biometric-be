CREATE TABLE employees (
                           id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
                           employee_code VARCHAR(50) NOT NULL UNIQUE,
                           full_name VARCHAR(150) NOT NULL,
                           email VARCHAR(150),
                           created_at DATETIME2 DEFAULT GETDATE()
);

CREATE TABLE face_profiles (
                               id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
                               employee_id UNIQUEIDENTIFIER NOT NULL,
                               azure_person_id VARCHAR(100),
                               face_image_url VARCHAR(500),
                               created_at DATETIME2 DEFAULT GETDATE(),

                               CONSTRAINT fk_face_employee FOREIGN KEY (employee_id)
                                   REFERENCES employees(id)
);

CREATE TABLE speech_logs (
                             id UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
                             employee_id UNIQUEIDENTIFIER,
                             transcript NVARCHAR(MAX),
                             confidence FLOAT,
                             created_at DATETIME2 DEFAULT GETDATE(),

                             CONSTRAINT fk_speech_employee FOREIGN KEY (employee_id)
                                 REFERENCES employees(id)
);
