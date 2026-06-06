package com.isacsabino.perfilestudantiljava;

public record PerfilResponse(
        String nome,
        int idade,
        double altura,
        boolean estudandoJava,
        int idadeNoProximoAno,
        String statusIdade,
        String situacaoNota,
        String mensagem
) {
}
