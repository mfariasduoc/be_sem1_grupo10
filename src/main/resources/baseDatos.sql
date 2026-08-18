DROP TABLE IF EXISTS transacciones_procesadas;
DROP TABLE IF EXISTS intereses_procesados;
DROP TABLE IF EXISTS cuentas_anuales_procesadas;

CREATE TABLE transacciones_procesadas (
    id VARCHAR(50) PRIMARY KEY,
    fecha VARCHAR(20),
    monto DOUBLE PRECISION,
    tipo VARCHAR(20),
    estado VARCHAR(50)
);

CREATE TABLE intereses_procesados (
    cuenta_id VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100),
    saldo_original DOUBLE PRECISION,
    interes_aplicado DOUBLE PRECISION,
    saldo_final DOUBLE PRECISION,
    tipo VARCHAR(50)
);

CREATE TABLE cuentas_anuales_procesadas (
    cuenta_id VARCHAR(50),
    fecha VARCHAR(20),
    transaccion VARCHAR(100),
    monto DOUBLE PRECISION,
    descripcion VARCHAR(255)
);