import org.example.Biblioteca;
import org.example.Cliente;
import org.example.Livro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BibliotecaTeste {

    private Biblioteca biblioteca;
    private Livro livro1;
    private Livro livro2;
    private Livro livro3;
    private Cliente cliente1;
    private Cliente cliente2;
    private Cliente cliente3;

    @BeforeEach
    void setUp() {
        biblioteca = new Biblioteca();
        livro1 = new Livro("Teste de Software", "Zé");
        livro2 = new Livro("Spring Boot", "Maria");
        livro3 = new Livro("Sistemas Web", "Zezinha");
        cliente1 = new Cliente("Joca da Silva");
        cliente2 = new Cliente("Zezilda de Souza");
        cliente3 = new Cliente("Chica de Souza");

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);
        biblioteca.adicionarCliente(cliente1);
        biblioteca.adicionarCliente(cliente2);
        biblioteca.adicionarCliente(cliente3);
    }

    @DisplayName("Emprestar um livro")
    @Test
    void emprestarLivroComSucesso() {
        System.out.println("\nTeste: livro disponível");
        boolean resultado = biblioteca.emprestarLivro(livro1, cliente1);

        assertTrue(resultado, "O empréstimo deveria ser bem-sucedido.");
        assertEquals("Emprestado", livro1.getStatus(), "O status do livro deveria ser 'Emprestado'.");
        assertTrue(cliente1.getLivrosEmprestados().contains(livro1), "O livro deveria estar na lista do cliente.");
    }

    @DisplayName("Tentar emprestar um livro não disponível")
    @Test
    void emprestarLivroIndisponivel() {
        System.out.println("\nTeste: livro indisponível");
        biblioteca.emprestarLivro(livro2, cliente2);

        boolean resultado = biblioteca.emprestarLivro(livro2, cliente3);

        assertFalse(resultado, "Resultado esperado: falha, pois o livro já está emprestado.");
        assertFalse(cliente3.getLivrosEmprestados().contains(livro2), "Resultado esperado: O livro não deve estar na lista do segundo cliente.");
    }


    @DisplayName("Devolução de livro")
    @Test
    void devolverLivroComSucesso() {
        System.out.println("Teste: devolver um livro");
        biblioteca.emprestarLivro(livro1, cliente3);

        boolean resultado = biblioteca.devolverLivro(livro1, cliente3);

        assertTrue(resultado, "Resultado esperado: Devolução bem-sucedida.");
        assertEquals("Disponível", livro1.getStatus(), "Resultado esperado: Status 'Disponível'.");
        assertFalse(cliente3.getLivrosEmprestados().contains(livro1), "Resultado esperado: O livro não deve estar na lista do primeiro cliente.");
    }

    @DisplayName("Devolução de livro por outro cliente")
    @Test
    void devolverLivroDeClienteDiferente() {
        System.out.println("\nTeste: devolver livro de cliente diferente");
        biblioteca.emprestarLivro(livro3, cliente2);

        boolean resultado = biblioteca.devolverLivro(livro3, cliente1);

        assertFalse(resultado, "Resultado esperado: falha.");
        assertEquals("Emprestado", livro3.getStatus(), "Resultado esperado: O status do livro permanece o mesmo.");
        assertTrue(cliente2.getLivrosEmprestados().contains(livro3), "Resultado esperado: Livro na lista do cliente1.");
    }

    @DisplayName("Busca um livro pelo título")
    @Test
    void buscarLivroPorTituloEncontrado() {
        System.out.println("\nTeste: busca de livro por título");
        System.out.println("Não tem um print para exibir, faz apenas um for each");
        Livro livroEncontrado = biblioteca.buscarLivroPorTitulo("Spring Boot");

        assertNotNull(livroEncontrado, "Resultado esperado: Livro encontrado.");
        assertEquals("Spring Boot", livroEncontrado.getTitulo(), "O título do livro encontrado deveria ser 'Spring Boot'.");
    }

    @DisplayName("Tenta buscar um livro que não está no acervo")
    @Test
    void buscarLivroPorTituloNaoEncontrado() {
        System.out.println("\nTeste: busca de livro por título não encontrado");
        System.out.println("Não tem um print para exibir, faz apenas um for each");
        Livro livroNaoEncontrado = biblioteca.buscarLivroPorTitulo("Design Patterns");

        assertNull(livroNaoEncontrado, "Resultado esperado: O livro não deve ser encontrado.");
    }
}