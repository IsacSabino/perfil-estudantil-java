const form = document.getElementById("perfilForm");
const resultado = document.getElementById("resultado");

form.addEventListener("submit", async function (event) {
    event.preventDefault();

    const dadosPerfil = {
        nome: document.getElementById("nome").value,
        idade: Number(document.getElementById("idade").value),
        altura: Number(document.getElementById("altura").value),
        nota: Number(document.getElementById("nota").value),
        estudandoJava: document.getElementById("estudandoJava").checked
    };

    try {
        const resposta = await fetch("/api/perfil", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(dadosPerfil)
        });

        if (!resposta.ok) {
            throw new Error("Nao foi possivel analisar o perfil.");
        }

        const perfil = await resposta.json();

        resultado.hidden = false;
        resultado.innerHTML = `
            <h2>Resultado do Perfil</h2>
            <p><strong>Nome:</strong> ${perfil.nome}</p>
            <p><strong>Idade:</strong> ${perfil.idade} anos</p>
            <p><strong>Altura:</strong> ${perfil.altura}</p>
            <p><strong>Ano que vem:</strong> ${perfil.idadeNoProximoAno} anos</p>
            <p><strong>Status:</strong> ${perfil.statusIdade}</p>
            <p><strong>Situacao:</strong> ${perfil.situacaoNota}</p>
            <p><strong>Mensagem:</strong> ${perfil.mensagem}</p>
        `;
    } catch (error) {
        resultado.hidden = false;
        resultado.innerHTML = `
            <h2>Algo deu errado</h2>
            <p>${error.message}</p>
        `;
    }
});
