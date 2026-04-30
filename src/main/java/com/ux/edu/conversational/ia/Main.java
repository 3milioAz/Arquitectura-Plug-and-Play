package com.ux.edu.conversational.ia;

import com.ux.edu.conversational.ia.AgenteConversacional;
import com.ux.edu.conversational.ia.Phi3Strategy;

public class Main {

    public static void main(String[] args) {

        AgenteConversacional miAgente = new AgenteConversacional();

        // 1. Usamos Llama3 para una tarea compleja

        miAgente.setModelo(new Llama3Strategy());
        miAgente.interactuar("Como esta el clima hoy?");

        System.out.println("---");

        // 2. Cambiamos a Mistral en tiempo de ejecución por su rapidez

        miAgente.setModelo(new MistralStrategy());
        miAgente.interactuar("Dime un chiste");

        System.out.println("---");

        // Estrategia agregada
        miAgente.setModelo(new Phi3Strategy());
        miAgente.interactuar("Dame consejos de estudio");

    }
}