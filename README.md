# Payment Service

Este é o serviço de pagamento construído com Spring Boot, responsável por processar transações e atualizar o status dos pedidos via Kafka.

## Pré-requisitos

- Java 17 ou superior
- Gradle
- PostgreSQL
- Kafka

## Configuração

1. Copie o arquivo `.env.example` para `.env`:
   ```bash
   cp .env.example .env
   ```

2. Edite o arquivo `.env` com suas configurações:
   ```
   DB_HOST=localhost
   DB_PORT=5432
   DB_NAME=payments_db
   DB_USER=your_user
   DB_PASSWORD=your_password

   KAFKA_BOOTSTRAP_SERVERS=localhost:9092
   ```

   Certifique-se de que o PostgreSQL e o Kafka estejam rodando com essas configurações.
## Execução

Para executar o projeto, use o Gradle Wrapper:

```bash
./gradlew bootRun
```

O serviço estará disponível em `http://localhost:8082`.

## Fluxo de Funcionamento

1. O serviço consome mensagens do tópico Kafka `order.created`.
2. Processa o pagamento (simulação de gateway).
3. Persiste a transação no banco de dados.
4. Publica o resultado nos tópicos `payment.processed`.

(O texto inclui conteúdo gerado por inteligência artificial)
