# 📦 Pedido Service — Monitoramento Completo com Spring Boot, Prometheus, Grafana & Docker

Este projeto demonstra a implementação de um **stack completo de observabilidade** em uma aplicação **Spring Boot** usando:

- 📊 **Micrometer** para coleta de métricas
- 🔎 **Prometheus** para scraping, consulta e alertas
- 📈 **Grafana** para visualização em dashboards
- 🐋 **Docker Compose** para orquestração
- 🧾 Logs estruturados (pronto para integrar com Grafana Loki/ELK)

A aplicação simula um serviço de e-commerce chamado **PedidoService**, responsável pelo processamento de pedidos e exposição de métricas técnicas e de negócio.

---

## 🚀 Tecnologias Utilizadas

| Componente      | Finalidade |
|----------------|------------|
| Spring Boot + Actuator | Métricas, healthcheck, endpoints de observabilidade |
| Micrometer (Prometheus Registry) | Exposição de métricas customizadas e técnicas |
| Prometheus     | Armazenamento de métricas e alertas |
| Grafana        | Dashboards e visualização de métricas |
| Docker Compose | Orquestração dos serviços |
| Java 17+ / Maven | Build da aplicação |

---

## 📌 Métricas monitoradas

### 📍 Técnicas
- Uso de CPU e memória da JVM
- Tempo de resposta por endpoint (latência)
- Throughput de requisições (RPS)
- Erros HTTP (4xx/5xx)
- Threads, GC, Heap

### 📍 Negócio
- Quantidade de pedidos criados por minuto
- Valor médio dos pedidos
- Taxa de sucesso e falha no processamento

---

## 🧪 Endpoints principais

| Recurso | Método | URL |
|---------|--------|-----|
| Criar pedido | `POST` | `/pedidos` |
| Listar pedidos | `GET` | `/pedidos` |
| Actuator Health | `GET` | `/actuator/health` |
| Métricas Prometheus | `GET` | `/actuator/prometheus` |

---

## 🐋 Subindo o ambiente com Docker

### 1️⃣ Iniciar Prometheus + Grafana
Entre na pasta `/monitoring` e execute:

```sh
docker compose up -d

2️⃣ Rodar a aplicação Spring Boot

Entre na pasta /pedido-service e execute:

./mvnw spring-boot:run


🌍 URLs de acesso
Serviço	URL
API PedidoService	http://localhost:8080

Actuator Prometheus	http://localhost:8080/actuator/prometheus

Prometheus UI	http://localhost:9090

Grafana	http://localhost:3000

Login Grafana	admin / admin

🔧 Configuração de data source Prometheus no Grafana

URL do Prometheus:
http://prometheus:9090


📊 Dashboards recomendados (importar pelo ID no Grafana)
Dashboard	ID Grafana
JVM Micrometer	4701
Spring Boot Observability	6756

📡 Exemplo de alerta Prometheus
- alert: HighErrorRate
  expr: rate(http_server_errors_total[1m]) > 5
  for: 1m
  labels:
    severity: critical
  annotations:
    summary: "Taxa alta de erros HTTP"
    description: "Mais de 5 erros HTTP 5xx por minuto"


📁 Estrutura do projeto
pedido-monitoring/
│
├── pedido-service/        # Código do Spring Boot
│   ├── src/main/java/...
│   ├── pom.xml
│   └── application.yml
│
├── monitoring/            # Infra de observabilidade
│   ├── docker-compose.yml
│   └── prometheus.yml
│
└── README.md


🧩 Futuras melhorias

📌 Logs estruturados integrados com Grafana Loki

📌 Tracing distribuído (OpenTelemetry + Jaeger/Tempo)

📌 Métricas para Kafka/RabbitMQ (se aplicável)

📌 Deploy em Kubernetes (Helm Charts)

📌 Pipeline CI/CD



📚 Referências

Spring Boot: https://spring.io/projects/spring-boot

Micrometer: https://micrometer.io/docs

Prometheus: https://prometheus.io

Grafana: https://grafana.com/docs

Docker: https://docs.docker.com/

