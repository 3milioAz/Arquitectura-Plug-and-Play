package com.ux.edu.conversational.ia;

import com.ux.edu.conversational.ia.InteligenciaArtificialStrategy;
import com.ux.edu.conversational.ia.PromptBuilder;

public class AgenteConversacional {

    private InteligenciaArtificialStrategy modelo;

    public void setModelo(InteligenciaArtificialStrategy modelo) {
        this.modelo = modelo;
        System.out.println("Modelo actual: " + modelo.getNombreModelo());
    }

    public void interactuar(String mensaje) {

        if (modelo == null) {
            System.out.println("No hay modelo seleccionado.");
            return;
        }

        PromptBuilder builder = new PromptBuilder();

        String prompt = builder
                .setRol("Asistente inteligente")
                .setInstruccion(mensaje)
                .setFormato("Respuesta clara")
                .build();

        // Mostrar prompt
        System.out.println(" ---------- Prompt ---------- \n" + prompt + "\n ---------------------------- ");

        // Mostrar respuesta del agente
        String respuesta = modelo.generarRespuesta(prompt);
        System.out.println(respuesta);
    }

}