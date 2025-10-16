package locadora.service;
import locadora.model.Cliente;

public interface INotificacao {
    void enviar(Cliente cliente, String mensagem);
}
