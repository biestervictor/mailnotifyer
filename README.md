# MailNotifier

REST API & WebUI for sending emails via Mailjet.

## Features

- REST API for sending emails
- WebUI for composing and viewing messages
- MongoDB for message history
- External Secret integration for Mailjet credentials
- Helm charts for Kubernetes deployment
- GitHub Actions CI/CD pipeline

## Tech Stack

- Spring Boot 4.0.4
- Thymeleaf
- MongoDB
- Mailjet SMTP
- Kubernetes/Helm
- GitHub Actions

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/mail/send` | Send an email |
| GET | `/api/v1/mail/messages` | Get all messages |
| GET | `/api/v1/mail/messages/{id}` | Get message by ID |
| GET | `/api/v1/mail/messages/status/{status}` | Get messages by status |

## REST API Request Example

```json
POST /api/v1/mail/send
{
  "subject": "Test Email",
  "textContent": "Hello World",
  "toEmails": ["recipient@example.com"]
}
```

## Local Development

```bash
# Using Maven wrapper
./mvnw spring-boot:run

# Or with local MongoDB
mvn spring-boot:run
```

## Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| MAILJET_API_KEY | Mailjet API Key | - |
| MAILJET_API_SECRET | Mailjet API Secret | - |
| MAILNOTIFIER_MAIL_FROM | Default sender email | noreply@example.com |
| SPRING_DATA_MONGODB_URI | MongoDB connection string | mongodb://localhost:27017/mailnotifyer |

## Helm Deployment

```bash
# Add the repo (if published)
helm repo add mailnotifyer https://ghcr.io/biestervictor/mailnotifyer

# Install
helm install mailnotifyer ./helmcharts -n mailnotifyer --create-namespace

# Or with values file
helm install mailnotifyer ./helmcharts -n mailnotifyer -f helmcharts/values-dev.yaml
```

## External Secrets

The following secrets must be configured in Azure Key Vault:

- `mailJetApiKey` - Mailjet API Key
- `mailJetApiSecret` - Mailjet API Secret
- `mailnotifyerMailFrom` - Default sender email
- `mailnotifyerMailReplyTo` - Default reply-to email
