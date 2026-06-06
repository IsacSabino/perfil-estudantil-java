package com.isacsabino.perfilestudantiljava;

public record PerfilRequest(
        String nome,
        int idade,
        double altura,
        int nota,
        boolean estudandoJava
) {
}
