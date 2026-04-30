package com.ux.edu.conversational.ia;

// Estrategia 2: Mistral (Pensado para velocidad)

import com.ux.edu.conversational.ia.InteligenciaArtificialStrategy;

public class MistralStrategy implements InteligenciaArtificialStrategy {

    @Override
    public String generarRespuesta(String prompt) {

        String lower = prompt.toLowerCase();

        if (lower.contains("chiste")) {
            return "[Mistral]: Generando humor... respondiendo acerca de: " + prompt;
        }

        return "[Mistral]: Respuesta rápida... respondiendo acerca de: " + prompt;
    }

    @Override
    public String getNombreModelo() {
        return "Mistral";
    }
}
