package br.com.aula5.sistema_produtos.service;

public class CategoriaNotFoundException extends RuntimeException {
    public CategoriaNotFoundException(Long id) {
        super("Categoria com ID " + id + " não encontrada!");
    }
}
