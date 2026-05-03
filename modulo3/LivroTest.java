import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LivroTest {

    private Autor autor;
    private Livro livro1;
    private Livro livro2;

    @BeforeEach
    public void setUp() {
        // Instâncias exigidas pela regra
        autor = new Autor("Jess", "Brasileira");
        livro1 = new Livro("Java Basico", autor, "tecnologia", true);
        livro2 = new Livro("Java Avançado", autor, "tecnologia", false);
    }

    @Test
    public void testGettersESetters() {
        assertEquals("Java Basico", livro1.getTitulo());
        livro1.setTitulo("Java Muito Básico");
        assertEquals("Java Muito Básico", livro1.getTitulo());

        assertEquals(autor, livro1.getAutor());
        Autor novoAutor = new Autor("Alan Turing", "Inglês");
        livro1.setAutor(novoAutor);
        assertEquals(novoAutor, livro1.getAutor());

        assertEquals("tecnologia", livro1.getGenero());
        livro1.setGenero("TI");
        assertEquals("TI", livro1.getGenero());

        assertTrue(livro1.isDisponivel());
        livro1.setDisponivel(false);
        assertFalse(livro1.isDisponivel());
    }

    @Test
    public void testEmprestar() {
        // Testando o empréstimo em um livro disponível (livro1)
        livro1.emprestar();
        assertFalse(livro1.isDisponivel(), "O status do livro deveria mudar para falso (indisponível) após ser emprestado.");

        // Testando o empréstimo em um livro indisponível (livro2)
        livro2.emprestar();
        assertFalse(livro2.isDisponivel(), "O livro 2 já estava indisponível e deve continuar indisponível.");
    }

    @Test
    public void testDevolver() {
        // Testando a devolução de um livro indisponível (livro2)
        livro2.devolver();
        assertTrue(livro2.isDisponivel(), "O status do livro deveria mudar para verdadeiro (disponível) após ser devolvido.");
    }
}