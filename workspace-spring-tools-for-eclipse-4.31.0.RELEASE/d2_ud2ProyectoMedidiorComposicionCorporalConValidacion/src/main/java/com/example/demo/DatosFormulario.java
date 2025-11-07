package com.example.demo;

public class DatosFormulario {
    private double peso;    // Kg
    private double estatura; // Metros
    private int edad;
    private int genero; // 1 = Hombre, 2 = Mujer

    // Getters y Setters
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getEstatura() { return estatura; }
    public void setEstatura(double estatura) { this.estatura = estatura; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public int getGenero() { return genero; }
    public void setGenero(int genero) { this.genero = genero; }
}
