package locadora.service;

import locadora.model.Cliente;


public class NotificacaoService implements INotificacao {
    @Override
    public void enviar(Cliente cliente, String mensagem) {
        System.out.println("📧 Email enviado para " + cliente.getEmail() + ": " + mensagem);
    }
}
