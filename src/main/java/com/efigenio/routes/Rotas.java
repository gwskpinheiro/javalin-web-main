package com.efigenio.routes;

import com.efigenio.controllers.ContatoController;
import com.efigenio.controllers.IndexController;

import io.javalin.Javalin;

public class Rotas {
    private final ContatoController contatoController;
    private final IndexController indexController;

    public Rotas() {
        this.contatoController = new ContatoController();
        this.indexController = new IndexController();
    }

    public void registraRotas(Javalin app) {

        // Página inicial
        app.get("/", indexController.get);

        // Formulário de cadastro (view)
        app.get("/cadastro", contatoController.get);

        // CRUD de Contatos
        app.post("/contatos", contatoController.post);         // cria novo contato
        app.get("/contatos", contatoController.listar);        // lista todos
        app.get("/contatos/{id}", contatoController.buscarPorId); // busca contato pelo id
        app.delete("/contatos/{id}", contatoController.deletar);  // remove contato
    }
}
