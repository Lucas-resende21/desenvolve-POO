import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {

    @Test
    public void testGetESetNome() {
        Usuario usuario = new Usuario("Gabriel", 21);
        assertEquals("Gabriel", usuario.getNome());
        
        usuario.setNome("Gabriel Silva");
        assertEquals("Gabriel Silva", usuario.getNome());
    }

    @Test
    public void testGetESetIdade() {
        Usuario usuario = new Usuario("Gabriel", 21);
        assertEquals(21, usuario.getIdade());
        
        usuario.setIdade(22);
        assertEquals(22, usuario.getIdade());
    }
}