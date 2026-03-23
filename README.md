# IFSP-PTB - PTBDAMS: APIs REST - Tutorial

**Autor:** Lidia Galdino

## Sobre o Projeto

Este tutorial exemplifica a implementação de dois microsserviços demonstrando a comunicação direta (síncrona) entre eles. O projeto faz parte da disciplina **"Desenvolvimento de APIs e Microsserviços"** do curso TADS - Campus Pirituba.

## Cenário Proposto

O projeto consiste em dois microsserviços que se comunicam entre si:

### Microsserviço 1 – Pedidos (Pedido Service)
- **Endpoint:** `/pedidos/{id}`
- **Responsabilidade:** Consultar dados do produto através do microsserviço de produtos

### Microsserviço 2 – Produtos (Produto Service)
- **Endpoint:** `/produtos/{id}`
- **Responsabilidade:** Retornar dados mockados do produto

## Tecnologias Utilizadas

- **Java** - Linguagem de programação principal
- **Spring Boot** - Framework para construção das APIs REST
- **Docker** - Containerização e orquestração dos serviços
- **REST API** - Padrão arquitetural para comunicação

## Como Executar o Projeto

### Pré-requisitos
- Docker e Docker Compose instalados
- Java 11 ou superior (para desenvolvimento local)

### Subindo os Containers

```bash
docker compose up --build
```
### O que acontece?

O Docker builda as imagens dos dois serviços

Cria containers separados para cada serviço

Cria uma rede interna para comunicação entre os containers

Permite comunicação entre serviços utilizando os nomes dos serviços (produto-service)

### Testando a Comunicação

1. Acesse o endpoint do serviço de pedidos para consultar um pedido específico:

```bash
curl http://localhost:8080/pedidos/1
```

2. Acesso o serviço de produtos para consultar um produto específico:

```bash
curl http://localhost:8083/produtos/1
```





