package notification;

public abstract class NotificacaoFactory {
    // Factory Method
    public abstract Notificacao criarNotificacao();

    // Uma operação comum que usa o produto criado
    public void notificar(String mensagem) {
        Notificacao notificacao = criarNotificacao();
        notificacao.enviar(mensagem);
    }
}
