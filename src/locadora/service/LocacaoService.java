package locadora.service;

import locadora.model.*;

public class LocacaoService {
    private INotificacao notificacao; // DIP (Depende da abstração)

    public LocacaoService(INotificacao notificacao) {
        this.notificacao = notificacao;
    }

    public Locacao alugar(Cliente cliente, Filme filme) {
        if (!filme.isDisponivel()) {
            throw new IllegalArgumentException("Filme indisponível.");
        }

        filme.setDisponivel(false);
        Locacao locacao = new Locacao(cliente, filme);

        notificacao.enviar(cliente, "Você alugou o filme: " + filme.getTitulo());
        return locacao;
    }

    public void devolver(Locacao locacao) {
        locacao.getFilme().setDisponivel(true);
        notificacao.enviar(locacao.getCliente(), "Obrigado por devolver o filme!");
    }
}
