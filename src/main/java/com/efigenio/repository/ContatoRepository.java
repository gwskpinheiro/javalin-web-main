package com.efigenio.repository;

import com.efigenio.models.Contato;
import java.util.List;
import java.util.Optional;

public interface ContatoRepository {
    List<Contato> findAll();
    Optional<Contato> findById(int id);
    void save(Contato contato);
    void delete(int id);
}
