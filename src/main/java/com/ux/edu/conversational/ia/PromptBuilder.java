package com.ux.edu.conversational.ia;

public class PromptBuilder {

    private String rol;
    private String instruccion;
    private String formato;

    public PromptBuilder setRol(String rol) {
        this.rol = rol;
        return this;
    }

    public PromptBuilder setInstruccion(String instruccion) {
        this.instruccion = instruccion;
        return this;
    }

    public PromptBuilder setFormato(String formato) {
        this.formato = formato;
        return this;
    }

    public String build() {
        return "### ROL ###\n" + rol + "\n\n" +
                "### INSTRUCCION ###\n" + instruccion + "\n\n" +
                "### FORMATO ###\n" + formato;
    }
}