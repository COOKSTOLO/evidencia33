package com.imc.model;

public class Persona {

    private int id;
    private String nombre;
    private int edad;
    private double altura; // en centímetros
    private double peso;   // en kilogramos
    private String sexo;
    private double imc;

    public Persona() {}

    public Persona(int id, String nombre, int edad, double altura, double peso, String sexo, double imc) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
        this.peso = peso;
        this.sexo = sexo;
        this.imc = imc;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public double getImc() { return imc; }
    public void setImc(double imc) { this.imc = imc; }
}
