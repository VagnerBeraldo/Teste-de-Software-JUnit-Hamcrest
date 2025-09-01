package org.example;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> acervo;
    private List<Cliente> clientes;

    public Biblioteca() {
        this.acervo = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        this.acervo.add(livro);
    }

    public void adicionarCliente(Cliente cliente) {
        this.clientes.add(cliente);
    }

    public Livro buscarLivroPorTitulo(String titulo) {
        for (Livro livro : acervo) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public boolean emprestarLivro(Livro livro, Cliente cliente) {
        if (livro != null && "Disponível".equals(livro.getStatus())) {
            livro.setStatus("Emprestado");
            cliente.adicionarLivroEmprestado(livro);
            System.out.println("Livro " + livro.getTitulo() + " emprestado para " + cliente.getNome() + ".");
            return true;
        } else {
            System.out.println("Livro " + livro.getTitulo() + ", não está disponível para " + cliente.getNome());
            return false;
        }
    }

    public boolean devolverLivro(Livro livro, Cliente cliente) {
        if (livro != null && cliente.getLivrosEmprestados().contains(livro)) {
            livro.setStatus("Disponível");
            cliente.removerLivroEmprestado(livro);
            System.out.println("Livro " + livro.getTitulo() + " devolvido por " + cliente.getNome() + ".");
            return true;
        } else {
            System.out.println("O livro " + livro.getTitulo() + ", não consta na lista do(a) cliente: " + cliente.getNome() + ".");
            return false;
        }
    }
}
