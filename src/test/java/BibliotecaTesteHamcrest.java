import org.example.Biblioteca;
import org.example.Cliente;
import org.example.Livro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class BibliotecaTesteHamcrest {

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

    @Test
    void emprestarLivroComSucesso() {
        boolean resultado = biblioteca.emprestarLivro(livro1, cliente1);

        assertThat(resultado, is(true));
        assertThat(livro1.getStatus(), is("Emprestado"));
        assertThat(cliente1.getLivrosEmprestados(), hasItem(livro1));
    }

    @Test
    void emprestarLivroIndisponivel() {
        biblioteca.emprestarLivro(livro2, cliente2);

        boolean resultado = biblioteca.emprestarLivro(livro2, cliente3);
        assertThat(resultado, is(false));
        assertThat(cliente3.getLivrosEmprestados(), not(hasItem(livro2)));
    }


    @Test
    void devolverLivroComSucesso() {
        biblioteca.emprestarLivro(livro1, cliente3);

        boolean resultado = biblioteca.devolverLivro(livro1, cliente3);
        assertThat(resultado, is(true));
        assertThat(livro1.getStatus(), is("Disponível"));
        assertThat(cliente3.getLivrosEmprestados(), not(hasItem(livro1)));
    }

    @Test
    void devolverLivroDeClienteDiferente() {
        biblioteca.emprestarLivro(livro3, cliente2);

        boolean resultado = biblioteca.devolverLivro(livro3, cliente1);
        assertThat(resultado, is(false));
        assertThat(livro3.getStatus(), is("Emprestado"));
        assertThat(cliente2.getLivrosEmprestados(), hasItem(livro3));
    }


    @Test
    void buscarLivroPorTituloNaoEncontrado() {
        Livro livroNaoEncontrado = biblioteca.buscarLivroPorTitulo("Design Patterns");

        assertThat(livroNaoEncontrado, is(nullValue()));
    }
}