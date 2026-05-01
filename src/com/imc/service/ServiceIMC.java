package com.imc.service;

import com.imc.model.Persona;
import com.imc.repository.ImcRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceIMC {

    @Autowired
    private ImcRepository imcRepository;

    public double calcularIMC(double peso, double alturaCm) {
        double alturaM = alturaCm / 100.0;
        return peso / (alturaM * alturaM);
    }

    public String clasificarIMC(double imc) {
        if (imc < 18.5) {
            return "Bajo peso";
        } else if (imc < 25.0) {
            return "Peso normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        } else {
            return "Obesidad";
        }
    }

    public void insertar(Persona persona) {
        double imc = calcularIMC(persona.getPeso(), persona.getAltura());
        persona.setImc(Math.round(imc * 100.0) / 100.0);
        imcRepository.insertar(persona);
    }

    public Persona leer(int id) {
        return imcRepository.leer(id);
    }

    public List<Persona> listarTodos() {
        return imcRepository.listarTodos();
    }

    public void actualizar(Persona persona) {
        double imc = calcularIMC(persona.getPeso(), persona.getAltura());
        persona.setImc(Math.round(imc * 100.0) / 100.0);
        imcRepository.actualizar(persona);
    }

    public void borrar(int id) {
        imcRepository.borrar(id);
    }
}
