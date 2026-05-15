package com.gabriel.bolao.bolaocopa.controller;

import com.gabriel.bolao.bolaocopa.model.User;
import com.gabriel.bolao.bolaocopa.repository.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Usuários", description = "Gerenciamento dos participantes do bolão")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    @Operation(summary = "Cadastra um novo participante", description = "Cria um usuário com nome, nacionalidade e e-mail")
    public User criar(@RequestBody User user) {
        return userRepository.save(user);
    }

    @GetMapping
    @Operation(summary = "Lista todos os usuários", description = "Retorna a lista completa de pessoas cadastradas no sistema")
    public List<User> listar() {
        return userRepository.findAll();
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui um usuário", description = "Remove um participante do banco de dados através do ID")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!userRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}