package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class CalculadoraGrasa {

    public double calcularGrasaCorporal(double peso, double estatura, int edad, int genero) {
        double imc = peso / (estatura * estatura);
        return (1.20 * imc) + (0.23 * edad) - (10.8 * genero) - 5.4;
    }

    public String clasificar(double grasa) {
        if (grasa < 8) {
            return "Muy bajo";
        } else if (grasa < 19) {
            return "Normal";
        } else if (grasa < 25) {
            return "Sobrepeso";
        } else {
            return "Obesidad";
        }
    }
}
