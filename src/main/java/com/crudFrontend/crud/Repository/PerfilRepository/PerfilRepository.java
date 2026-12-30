package com.crudFrontend.crud.Repository.PerfilRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudFrontend.crud.Model.Pessoa;

public interface PerfilRepository extends JpaRepository<Pessoa, Long> {
    Optional<Pessoa> findByEmail(String email);
}
