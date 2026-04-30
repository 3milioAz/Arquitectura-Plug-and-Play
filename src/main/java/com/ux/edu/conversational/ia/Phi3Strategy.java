package com.ux.edu.conversational.ia;

import com.ux.edu.conversational.ia.InteligenciaArtificialStrategy;

// el modelo de Microsoft en Ollama
public class Phi3Strategy implements InteligenciaArtificialStrategy {

    @Override
    public String generarRespuesta(String prompt) {

        String lower = prompt.toLowerCase();

        if (lower.contains("estudio")) {
            return "[Phi3]: Dando recomendaciones... respondiendo acerca de: " + prompt;
        }

        return "[Phi3]: Explicación equilibrada... respondiendo acerca de: " + prompt;
    }

    @Override
    public String getNombreModelo() {
        return "Phi3";
    }
}
