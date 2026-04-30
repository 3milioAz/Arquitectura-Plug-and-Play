package com.ux.edu.conversational.ia;

// Estrategia 1: Llama3 (Pensado para razonamiento)

import com.ux.edu.conversational.ia.InteligenciaArtificialStrategy;

public class Llama3Strategy implements InteligenciaArtificialStrategy {

    @Override
    public String generarRespuesta(String prompt) {

        String lower = prompt.toLowerCase();

        if (lower.contains("mat")) {
            return "[Llama3]: Las matemáticas son una disciplina que estudia números, estructuras y relaciones. "
                    + "Se utilizan para resolver problemas y modelar situaciones del mundo real.";
        }

        if (lower.contains("clima")) {
            return "[Llama3]: El clima de hoy se presenta templado con posibilidad de lluvias ligeras, "
                    + "temperatura aproximada entre 18°C y 24°C.";
        }

        return "[Llama3]: Puedo darte una explicación general sobre ese tema, "
                + "pero si deseas una respuesta más detallada, intenta ser más específico.";
    }

    @Override
    public String getNombreModelo() {
        return "Llama3";
    }
}