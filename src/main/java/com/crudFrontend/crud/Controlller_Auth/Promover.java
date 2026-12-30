package com.crudFrontend.crud.Controlller_Auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crudFrontend.crud.Model.Pessoa;
import com.crudFrontend.crud.Repository.PessoaRepository;
import com.crudFrontend.crud.Security.UserRole;

@RestController 
@RequestMapping("/promover")
public class Promover {

    private final PessoaRepository repository;

    public Promover(PessoaRepository repository) {
        this.repository = repository;
    }

    @PatchMapping("/{cpf}/promover")
    public ResponseEntity<?> promoverParaAdmin(@PathVariable String cpf) {
        Pessoa pessoa = this.repository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));

        // Altera o cargo para ADMIN
        pessoa.setRole(UserRole.ADMIN);
        this.repository.save(pessoa);

        return ResponseEntity.ok("Usuário " + pessoa.getNome() + " promovido a ADMIN com sucesso!");
    }
}
