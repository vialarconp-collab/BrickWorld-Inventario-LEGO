-- BrickWorld - Sistema de Gestión de Inventario LEGO
-- MySQL
-- =========================================================

SET NAMES utf8mb4;

DROP DATABASE IF EXISTS brickworld;
CREATE DATABASE brickworld CHARACTER SET utf8mb4;
USE brickworld;


-- TABLA: PROVEEDOR


CREATE TABLE proveedor (

                           rut VARCHAR(12) NOT NULL,
                           nombre_empresa VARCHAR(60) NOT NULL,
                           telefono VARCHAR(9) NOT NULL,

                           CONSTRAINT pk_proveedor PRIMARY KEY (rut),

                           CONSTRAINT ck_proveedor_nombre
                               CHECK (CHAR_LENGTH(nombre_empresa) BETWEEN 3 AND 60),

                           CONSTRAINT ck_proveedor_telefono
                               CHECK (CHAR_LENGTH(telefono) = 9)

);


-- TABLA: PRODUCTO



CREATE TABLE producto (

                          codigo VARCHAR(8) NOT NULL,
                          nombre VARCHAR(50) NOT NULL,
                          precio_base INT NOT NULL,
                          stock INT NOT NULL,
                          estado VARCHAR(20) NOT NULL,
                          rut_proveedor VARCHAR(12) NOT NULL,
                          tipo ENUM('SET', 'MINIFIGURA') NOT NULL,

                          CONSTRAINT pk_producto PRIMARY KEY (codigo),

                          CONSTRAINT fk_producto_proveedor
                              FOREIGN KEY (rut_proveedor)
                                  REFERENCES proveedor(rut),

                          CONSTRAINT ck_producto_nombre
                              CHECK (CHAR_LENGTH(nombre) BETWEEN 3 AND 50),

                          CONSTRAINT ck_precio
                              CHECK (precio_base > 0),

                          CONSTRAINT ck_stock
                              CHECK (stock >= 0),

                          CONSTRAINT ck_estado
                              CHECK (estado IN (
                                                'Activo',
                                                'Suspendido',
                                                'Descontinuado'
                                  ))

);
-- TABLA: SET LEGO


CREATE TABLE set_lego (

                          codigo VARCHAR(8) NOT NULL,
                          cantidad_piezas INT NOT NULL,
                          edad_recomendada INT NOT NULL,

                          CONSTRAINT pk_set_lego PRIMARY KEY (codigo),

                          CONSTRAINT fk_set_producto
                              FOREIGN KEY (codigo)
                                  REFERENCES producto(codigo)
                                  ON DELETE CASCADE,

                          CONSTRAINT ck_piezas
                              CHECK (cantidad_piezas BETWEEN 100 AND 10000),

                          CONSTRAINT ck_edad
                              CHECK (edad_recomendada BETWEEN 4 AND 18)

);


-- TABLA: MINIFIGURA


CREATE TABLE minifigura (

                            codigo VARCHAR(8) NOT NULL,
                            personaje VARCHAR(40) NOT NULL,
                            rareza VARCHAR(15) NOT NULL,

                            CONSTRAINT pk_minifigura PRIMARY KEY (codigo),

                            CONSTRAINT fk_minifigura_producto
                                FOREIGN KEY (codigo)
                                    REFERENCES producto(codigo)
                                    ON DELETE CASCADE,

                            CONSTRAINT ck_personaje
                                CHECK (CHAR_LENGTH(personaje) BETWEEN 3 AND 40),

                            CONSTRAINT ck_rareza
                                CHECK (rareza IN (
                                                  'Normal',
                                                  'Rara',
                                                  'Exclusiva'
                                    ))

);