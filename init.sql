CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS usuarios (
                                        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    nombre VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    capital_disponible DECIMAL(10,2) NOT NULL
    );

CREATE TABLE IF NOT EXISTS productos (
                                         id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    nombre VARCHAR(255) NOT NULL,
    descripcion TEXT,
    costo DECIMAL(10,2) NOT NULL,
    porcentaje_retorno DECIMAL(5,2) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT true
    );

CREATE TABLE IF NOT EXISTS simulaciones (
                                            id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    usuario_id UUID NOT NULL,
    fecha_simulacion TIMESTAMP NOT NULL,
    capital_disponible DECIMAL(10,2) NOT NULL,
    ganancia_total DECIMAL(10,2) NOT NULL,
    productos_seleccionados JSONB NOT NULL
    );

-- 5 usuarios mínimo
INSERT INTO usuarios (nombre, email, capital_disponible) VALUES
                                                             ('Juan Pérez',    'juan.perez@email.com',    5000.00),
                                                             ('María García',  'maria.garcia@email.com',  8000.00),
                                                             ('Carlos López',  'carlos.lopez@email.com',  3000.00),
                                                             ('Ana Martínez',  'ana.martinez@email.com',  4500.00),
                                                             ('Luis Torres',   'luis.torres@email.com',   2000.00);

-- 8 productos mínimo
INSERT INTO productos (nombre, descripcion, costo, porcentaje_retorno, activo) VALUES
                                                                                   ('Fondo Acciones Tech',    'Fondo de inversión en acciones tecnológicas',       1000.00, 8.50,  true),
                                                                                   ('Bonos Corporativos AAA', 'Bonos corporativos de alta calificación',            500.00, 5.25,  true),
                                                                                   ('ETF Global',             'ETF diversificado de mercados globales',            1500.00, 12.00, true),
                                                                                   ('Fondo de Dividendos',    'Fondo enfocado en empresas con altos dividendos',    800.00, 6.75,  true),
                                                                                   ('Bonos del Tesoro',       'Bonos emitidos por el gobierno nacional',           1200.00, 4.50,  true),
                                                                                   ('Fondo Conservador',      'Fondo de bajo riesgo para inversores conservadores', 600.00, 3.25,  true),
                                                                                   ('Cuenta de Ahorro Plus',  'Cuenta de ahorro con rendimiento mejorado',          300.00, 2.80,  true),
                                                                                   ('Fondo Premium',          'Fondo de alto rendimiento para grandes inversores',  3000.00, 15.00, true);