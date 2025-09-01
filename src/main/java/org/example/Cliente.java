package org.example;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private List<Livro> livrosEmprestados;

    public Cliente(String nome) {
        this.nome = nome;
        this.livrosEmprestados = new ArrayList<>();
    }


    public String getNome() {
        return nome;
    }

    public List<Livro> getLivrosEmprestados() {
        return livrosEmprestados;
    }


    public void adicionarLivroEmprestado(Livro livro) {
        if (livro != null) {
            this.livrosEmprestados.add(livro);
        }
    }

    public void removerLivroEmprestado(Livro livro) {
        this.livrosEmprestados.remove(livro);
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", livrosEmprestados=" + livrosEmprestados.size() +
                '}';
    }
}