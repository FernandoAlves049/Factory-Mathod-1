```mermaid
classDiagram
    class Notificacao {
        <<interface>>
        +enviar(mensagem: String)
    }

    class EmailNotificacao {
        +enviar(mensagem: String)
    }

    class SmsNotificacao {
        +enviar(mensagem: String)
    }

    class PushNotificacao {
        +enviar(mensagem: String)
    }

    Notificacao <|.. EmailNotificacao
    Notificacao <|.. SmsNotificacao
    Notificacao <|.. PushNotificacao

    class NotificacaoFactory {
        <<abstract>>
        +criarNotificacao() Notificacao
        +notificar(mensagem: String)
    }

    class EmailNotificacaoFactory {
        +criarNotificacao() Notificacao
    }

    class SmsNotificacaoFactory {
        +criarNotificacao() Notificacao
    }

    class PushNotificacaoFactory {
        +criarNotificacao() Notificacao
    }

    NotificacaoFactory <|-- EmailNotificacaoFactory
    NotificacaoFactory <|-- SmsNotificacaoFactory
    NotificacaoFactory <|-- PushNotificacaoFactory

    EmailNotificacaoFactory ..> EmailNotificacao : cria
    SmsNotificacaoFactory ..> SmsNotificacao : cria
    PushNotificacaoFactory ..> PushNotificacao : cria
```
