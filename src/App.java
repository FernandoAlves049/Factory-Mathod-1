import notification.EmailNotificacaoFactory;
import notification.NotificacaoFactory;
import notification.PushNotificacaoFactory;
import notification.SmsNotificacaoFactory;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("--- Sistema de Notificações ---");
        
        NotificacaoFactory emailFactory = new EmailNotificacaoFactory();
        emailFactory.notificar("Bem-vindo ao nosso serviço!");

        NotificacaoFactory smsFactory = new SmsNotificacaoFactory();
        smsFactory.notificar("Seu código de verificação é 12345");

        NotificacaoFactory pushFactory = new PushNotificacaoFactory();
        pushFactory.notificar("Você tem uma nova mensagem no aplicativo.");
    }
}
