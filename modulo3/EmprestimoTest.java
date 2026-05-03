import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class EmprestimoTest {

    private Date dataRetirada;
    private Date dataDevolucao;
    private Livro livro;
    private Usuario usuario;
    private Emprestimo emprestimo;

    @BeforeEach
    public void setUp() {
        // Instâncias exigidas pela regra
        dataRetirada = new Date();
        dataDevolucao = new Date();
        livro = new Livro("Java Basics", new Autor("Alan Turing", "Inglês"), "Tecnologia", true);
        usuario = new Usuario("Gabriel", 21);
        
        emprestimo = new Emprestimo(livro, usuario, dataRetirada, dataDevolucao);
    }

    @Test
    public void testGettersESetters() {
        // Teste de Data de Retirada
        assertEquals(dataRetirada, emprestimo.getDataRetirada());
        Date novaDataRetirada = new Date(dataRetirada.getTime() + 100000);
        emprestimo.setDataRetirada(novaDataRetirada);
        assertEquals(novaDataRetirada, emprestimo.getDataRetirada());

        // Teste de Data de Devolução
        assertEquals(dataDevolucao, emprestimo.getDataDevolucao());
        Date novaDataDevolucao = new Date(dataDevolucao.getTime() + 200000);
        emprestimo.setDataDevolucao(novaDataDevolucao);
        assertEquals(novaDataDevolucao, emprestimo.getDataDevolucao());

        // Teste de Livro
        assertEquals(livro, emprestimo.getLivro());
        Livro novoLivro = new Livro("Clean Code", new Autor("Robert C. Martin", "Americano"), "Tecnologia", true);
        emprestimo.setLivro(novoLivro);
        assertEquals(novoLivro, emprestimo.getLivro());

        // Teste de Usuário
        assertEquals(usuario, emprestimo.getUsuario());
        Usuario novoUsuario = new Usuario("Jess", 28);
        emprestimo.setUsuario(novoUsuario);
        assertEquals(novoUsuario, emprestimo.getUsuario());
    }
    
    @Test
    public void testStatusLivroNoMomentoDoEmprestimo() {
        // Como a regra de negócio do módulo 2 pedia que a classe Emprestimo realizasse o empréstimo do livro em seu construtor
        assertFalse(emprestimo.getLivro().isDisponivel(), "O livro deve estar indisponível logo após o objeto de empréstimo ser instanciado.");
    }
}