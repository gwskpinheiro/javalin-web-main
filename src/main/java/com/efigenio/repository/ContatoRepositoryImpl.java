package com.efigenio.repository;

import com.efigenio.models.Contato;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ContatoRepositoryImpl implements ContatoRepository {

    private final List<Contato> contatos = new ArrayList<>();
    private int currentId = 1;

    @Override
    public List<Contato> findAll() {
        return contatos;
    }

    @Override
    public Optional<Contato> findById(int id) {
        return contatos.stream().filter(c -> c.getId() == id).findFirst();
    }

    @Override
    public void save(Contato contato) {
        if (contato.getId() == 0) { // novo
            contato.setId(currentId++);
            contatos.add(contato);
        } else { // atualização
            delete(contato.getId());
            contatos.add(contato);
        }
    }

    @Override
    public void delete(int id) {
        contatos.removeIf(c -> c.getId() == id);
    }
}
