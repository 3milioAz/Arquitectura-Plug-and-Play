package com.ux.edu.conversational.ia;

// el modelo de Microsoft en Ollama
public class Phi3Strategy implements InteligenciaArtificialStrategy {

    @Override
    public String generarRespuesta(String prompt) {
        return "[Phi3-Ollama]: Procesando solicitud: " + prompt;
    }

    @Override
    public String getNombreModelo() {
        return "Phi3";
    }

}