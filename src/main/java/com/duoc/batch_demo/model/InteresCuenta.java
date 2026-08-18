package com.duoc.batch_demo.model;

public class InteresCuenta {
    private String cuentaId;
    private String nombre;
    private Double saldoOriginal;
    private Integer edad;
    private String tipo;
    private Double interesAplicado;
    private Double saldoFinal;

    public InteresCuenta() {}

    // Getters y Setters
    public String getCuentaId() { return cuentaId; }
    public void setCuentaId(String cuentaId) { this.cuentaId = cuentaId; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getSaldoOriginal() { return saldoOriginal; }
    public void setSaldoOriginal(Double saldoOriginal) { this.saldoOriginal = saldoOriginal; }
    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Double getInteresAplicado() { return interesAplicado; }
    public void setInteresAplicado(Double interesAplicado) { this.interesAplicado = interesAplicado; }
    public Double getSaldoFinal() { return saldoFinal; }
    public void setSaldoFinal(Double saldoFinal) { this.saldoFinal = saldoFinal; }
}