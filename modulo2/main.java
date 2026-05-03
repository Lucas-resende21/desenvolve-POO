import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // 1. Criando os objetos base
        Autor autor = new Autor("Jessica Felix", "Nacionalidade Desconhecida");
        Livro livro = new Livro("Java for Beginners", autor, "Tecnologia");
        Usuario usuario = new Usuario("Lucas Rafael", 25);
        
        Date dataAtual = new Date(); // Pega a data e hora atual

        // 2. Realizando o primeiro empréstimo (sucesso)
        Emprestimo emprestimo1 = new Emprestimo(livro, usuario, dataAtual, dataAtual);

        // 3. Simulando a tentativa de emprestar o mesmo livro novamente (falha esperada)
        // Isso forçará o console a imprimir "O livro não está disponível"
        livro.emprestar();

        // 4. Imprimindo os resultados no formato esperado
        System.out.println("Livro: " + emprestimo1.getLivro().getTitulo());
        System.out.println("Autor: " + emprestimo1.getLivro().getAutor().getNome());
        System.out.println("Genero: " + emprestimo1.getLivro().getGenero());
        System.out.println("Usuario: " + emprestimo1.getUsuario().getNome());
        System.out.println("Idade: " + emprestimo1.getUsuario().getIdade());
        System.out.println("Data de Retirada: " + emprestimo1.getDataRetirada().toString());
        System.out.println("Data de Devolucao: " + emprestimo1.getDataDevolucao().toString());
    }
}