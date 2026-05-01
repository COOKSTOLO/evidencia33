package com.imc.controllers;

import com.imc.model.Persona;
import com.imc.service.ServiceIMC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerREST {

    @Autowired
    private ServiceIMC serviceIMC;

    // PUT http://localhost/Calculadora_IMC/insertar_IMC
    // Body JSON: { "nombre":"Juan", "edad":25, "altura":170, "peso":70, "sexo":"Masculino" }
    @RequestMapping(value = "/insertar_IMC", method = RequestMethod.PUT)
    public ResponseEntity<String> insertar(@RequestBody Persona persona) {
        serviceIMC.insertar(persona);
        return new ResponseEntity<>("Registro insertado correctamente", HttpStatus.CREATED);
    }

    // GET http://localhost/Calculadora_IMC/leerIMC?id=1
    @RequestMapping(value = "/leerIMC", method = RequestMethod.GET)
    public ResponseEntity<Persona> leer(@RequestParam int id) {
        Persona persona = serviceIMC.leer(id);
        if (persona != null) {
            return new ResponseEntity<>(persona, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // PATCH http://localhost/Calculadora_IMC/actualizar_IMC
    // Body JSON: { "id":1, "nombre":"Juan", "edad":26, "altura":170, "peso":72, "sexo":"Masculino" }
    @RequestMapping(value = "/actualizar_IMC", method = RequestMethod.PATCH)
    public ResponseEntity<String> actualizar(@RequestBody Persona persona) {
        serviceIMC.actualizar(persona);
        return new ResponseEntity<>("Registro actualizado correctamente", HttpStatus.OK);
    }

    // DELETE http://localhost/Calculadora_IMC/borrar_IMC?id=1
    @RequestMapping(value = "/borrar_IMC", method = RequestMethod.DELETE)
    public ResponseEntity<String> borrar(@RequestParam int id) {
        serviceIMC.borrar(id);
        return new ResponseEntity<>("Registro eliminado correctamente", HttpStatus.OK);
    }
}
