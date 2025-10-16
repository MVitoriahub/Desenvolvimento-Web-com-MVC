import locadora.model.*;
import locadora.service.*;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Maria", "maria@email.com");
        Filme filme = new Filme("Matrix");

        LocacaoService locacaoService = new LocacaoService(new NotificacaoService());

        Locacao locacao = locacaoService.alugar(cliente, filme);
        System.out.println("Locação feita: " + locacao.getFilme().getTitulo());

        locacaoService.devolver(locacao);
    }
}
