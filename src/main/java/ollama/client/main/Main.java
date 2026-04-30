package ollama.client.main;

import ollama.client.context.AgenteConversacional;
import ollama.client.context.Llama3Strategy;

public class Main {

    public static void main(String[] args) {

        AgenteConversacional miAgente = new AgenteConversacional();

        // Estrategia agregada
        miAgente.setModelo(new Llama3Strategy());
        miAgente.interactuar("Dame consejos de estudio");

    }
}