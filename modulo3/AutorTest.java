import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AutorTest {

    @Test
    public void testGetESetNome() {
        Autor autor = new Autor("Alan Turing", "Inglês");
        assertEquals("Alan Turing", autor.getNome());
        
        autor.setNome("Alan Mathison Turing");
        assertEquals("Alan Mathison Turing", autor.getNome());
    }

    @Test
    public void testGetESetNacionalidade() {
        Autor autor = new Autor("Jess", "Brasileira");
        assertEquals("Brasileira", autor.getNacionalidade());
        
        autor.setNacionalidade("Inglesa");
        assertEquals("Inglesa", autor.getNacionalidade());
    }
}