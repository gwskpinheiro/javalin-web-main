package com.efigenio.controllers;

import java.util.Map;
import com.efigenio.models.Contato;
import com.efigenio.repository.ContatoRepository;
import com.efigenio.repository.ContatoRepositoryImpl;

import io.javalin.http.Handler;

public class ContatoController {

    private final ContatoRepository repository = new ContatoRepositoryImpl();

    // Exibe formulário de cadastro
    public Handler get = ctx -> {
        ctx.render("cadastro.ftl");
    };

    // Cria contato (POST do formulário ou JSON)
    public Handler post = ctx -> {
        String nome = ctx.formParam("nome");
        String telefone = ctx.formParam("telefone");
        String email = ctx.formParam("email");

        Contato contato = new Contato(nome, email, telefone);
        repository.save(contato);

        String mensagem = "Contato: " + nome + " cadastrado com sucesso!";
        ctx.render("visualizarContato.ftl", Map.of("mensagem", mensagem));
    };

    // Lista todos os contatos (JSON)
    public Handler listar = ctx -> {
        ctx.json(repository.findAll());
    };

    // Busca contato por ID
    public Handler buscarPorId = ctx -> {
        int id = Integer.parseInt(ctx.pathParam("id"));
        repository.findById(id)
                  .ifPresentOrElse(
                      contato -> ctx.json(contato),
                      () -> ctx.status(404).result("Contato não encontrado")
                  );
    };

    // Deleta contato por ID
    public Handler deletar = ctx -> {
        int id = Integer.parseInt(ctx.pathParam("id"));
        repository.delete(id);
        ctx.status(204); // No Content
    };
}
