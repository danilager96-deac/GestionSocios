CREATE DATABASE IF NOT EXISTS club_deportivo CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE club_deportivo;

CREATE TABLE IF NOT EXISTS socios (
  id_socio INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(50),
  apellidos VARCHAR(50),
  dni VARCHAR(20) UNIQUE,
  telefono VARCHAR(20),
  email VARCHAR(100),
  fecha_alta DATE,
  estado ENUM('Activo','Inactivo') DEFAULT 'Activo'
);

CREATE TABLE IF NOT EXISTS actividades (
  id_actividad INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100),
  descripcion TEXT,
  horario VARCHAR(100),
  precio DECIMAL(8,2)
);

CREATE TABLE IF NOT EXISTS cuotas (
  id_cuota INT AUTO_INCREMENT PRIMARY KEY,
  id_socio INT,
  fecha DATE,
  importe DECIMAL(8,2),
  pagado BOOLEAN DEFAULT FALSE,
  FOREIGN KEY (id_socio) REFERENCES socios(id_socio)
);

CREATE TABLE IF NOT EXISTS instalaciones (
  id_instalacion INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100),
  tipo VARCHAR(50),
  disponible BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS reservas (
  id_reserva INT AUTO_INCREMENT PRIMARY KEY,
  id_socio INT,
  id_instalacion INT,
  fecha_reserva DATE,
  hora_inicio TIME,
  hora_fin TIME,
  FOREIGN KEY (id_socio) REFERENCES socios(id_socio),
  FOREIGN KEY (id_instalacion) REFERENCES instalaciones(id_instalacion)
);

CREATE TABLE IF NOT EXISTS usuarios (
  id_usuario INT AUTO_INCREMENT PRIMARY KEY,
  nombre_usuario VARCHAR(50) UNIQUE,
  contraseña VARCHAR(255),
  rol ENUM('Administrador','Empleado') DEFAULT 'Empleado'
);
