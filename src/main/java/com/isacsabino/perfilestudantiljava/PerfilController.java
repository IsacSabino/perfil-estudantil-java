package com.isacsabino.perfilestudantiljava;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PerfilController {
    @PostMapping("/api/perfil")
    public PerfilResponse analisarPerfil(@RequestBody PerfilRequest perfil) {
        int idadeNoProximoAno = perfil.idade() + 1;

        String statusIdade;
        if (perfil.idade() >= 18) {
            statusIdade = "Maior de idade";
        } else {
            statusIdade = "Menor de idade";
        }

        String situacaoNota;
        if (perfil.nota() >= 9) {
            situacaoNota = "Excelente";
        } else if (perfil.nota() >= 7) {
            situacaoNota = "Aprovado";
        } else if (perfil.nota() >= 5) {
            situacaoNota = "Recuperacao";
        } else {
            situacaoNota = "Reprovado";
        }

        String mensagem;
        if (perfil.estudandoJava()) {
            mensagem = "Voce esta no caminho certo estudando Java.";
        } else {
            mensagem = "Volte aos estudos e continue praticando Java.";
        }

        return new PerfilResponse(
                perfil.nome(),
                perfil.idade(),
                perfil.altura(),
                perfil.estudandoJava(),
                idadeNoProximoAno,
                statusIdade,
                situacaoNota,
                mensagem
        );
    }
}
