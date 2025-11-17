# Sistema de Cadastro de Livros 📚

Sistema de gerenciamento de acervo de livros desenvolvido com Spring Boot e implementando operações CRUD completas.

## 📋 Requisitos Funcionais

- **RF01 - Cadastrar Livro**: Sistema permite cadastrar novos livros com validação de ISBN único
- **RF02 - Listar Livros**: Sistema permite listar todos os livros, buscar por ID e por ISBN
- **RF03 - Atualizar Livro**: Sistema permite atualizar dados de livros existentes, impedindo alteração de ISBN para um já existente
- **RF04 - Remover Livro**: Sistema permite remover livros do catálogo com validação de existência

## 🏗️ Arquitetura

O projeto está organizado em 4 camadas:

1. **Interface (API)**: Controllers REST que preparam e resolvem requisições HTTP
2. **Aplicação**: Services com regras de controle de solicitações e transações JPA
3. **Domínio**: Entidades, interfaces de repositório e regras de negócio
4. **Infraestrutura**: Implementações de repositório, configurações Spring e acesso ao banco de dados

## 🛠️ Stack Tecnológica

- **Java 17+**
- **Spring Boot 3.2+**
- **Spring Data JPA**
- **H2 Database** (banco em memória)
- **JUnit 5** e **Mockito** (testes)
- **Maven** (gerenciamento de dependências)

## 📦 Estrutura do Projeto

```
LivrariaAtv/
├── src/
│   ├── main/
│   │   ├── java/com/livraria/
│   │   │   ├── interface/          # Camada de Interface (API)
│   │   │   │   ├── controller/     # Controllers REST
│   │   │   │   └── dto/            # DTOs de requisição e resposta
│   │   │   ├── application/        # Camada de Aplicação
│   │   │   └── service/            # Services com transações
│   │   │   ├── domain/             # Camada de Domínio
│   │   │   │   ├── model/          # Entidades
│   │   │   │   └── repository/     # Interfaces de repositório
│   │   │   ├── infrastructure/     # Camada de Infraestrutura
│   │   │   └── repository/         # Implementações de repositório
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/livraria/      # Testes unitários
├── pom.xml
└── README.md
```

## 🚀 Instalação e Execução

### Pré-requisitos

- Java 17 ou superior
- Maven 3.6+ (ou use o Maven Wrapper incluído)

### Passos para Executar

1. **Clone o repositório** (ou navegue até o diretório do projeto):
   ```bash
   cd LivrariaAtv
   ```

2. **Compile o projeto**:
   ```bash
   mvn clean compile
   ```

3. **Execute os testes** (opcional):
   ```bash
   mvn test
   ```

4. **Execute a aplicação**:
   ```bash
   mvn spring-boot:run
   ```

   Ou se preferir executar o JAR:
   ```bash
   mvn clean package
   java -jar target/livraria-atv-1.0.0.jar
   ```

5. **Acesse a aplicação**:
   - API REST: `http://localhost:8080/api/livros`
   - H2 Console: `http://localhost:8080/h2-console`
     - JDBC URL: `jdbc:h2:mem:livraria`
     - Username: `sa`
     - Password: (deixe em branco)

## 📡 Endpoints da API

### Base URL: `http://localhost:8080/api/livros`

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/api/livros` | Cadastrar novo livro |
| GET | `/api/livros` | Listar todos os livros |
| GET | `/api/livros/{id}` | Buscar livro por ID |
| GET | `/api/livros/isbn/{isbn}` | Buscar livro por ISBN |
| PUT | `/api/livros/{id}` | Atualizar livro |
| DELETE | `/api/livros/{id}` | Remover livro |

### Exemplo de Requisição (Cadastrar Livro)

```bash
curl -X POST http://localhost:8080/api/livros \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Dom Casmurro",
    "autor": "Machado de Assis",
    "isbn": "9788535911234",
    "anoPublicacao": 1899,
    "quantidadeEstoque": 10
  }'
```

### Exemplo de Resposta

```json
{
  "id": 1,
  "titulo": "Dom Casmurro",
  "autor": "Machado de Assis",
  "isbn": "9788535911234",
  "anoPublicacao": 1899,
  "quantidadeEstoque": 10
}
```

## 🧪 Testes

O projeto contém testes unitários para todas as operações CRUD:

- **LivroServiceTest**: Testa a camada de aplicação (regras de negócio)
- **LivroControllerTest**: Testa a camada de interface (endpoints REST)

Para executar os testes:

```bash
mvn test
```

## 📝 Modelo de Dados

### Livro

| Campo | Tipo | Descrição | Validações |
|-------|------|-----------|------------|
| id | Long | Identificador único | Gerado automaticamente |
| titulo | String | Título do livro | Obrigatório, 1-255 caracteres |
| autor | String | Autor do livro | Obrigatório, 1-255 caracteres |
| isbn | String | ISBN do livro | Obrigatório, único, 10-13 caracteres |
| anoPublicacao | Integer | Ano de publicação | Obrigatório, entre 1000-9999 |
| quantidadeEstoque | Integer | Quantidade em estoque | Obrigatório, não negativo |

## 🔒 Regras de Negócio

1. **ISBN Único**: Não é permitido cadastrar dois livros com o mesmo ISBN
2. **Atualização de ISBN**: Não é permitido alterar o ISBN de um livro para um já existente em outro livro
3. **Validação de Existência**: Antes de remover um livro, o sistema valida se ele existe
4. **Validação de Campos**: Todos os campos obrigatórios são validados antes de persistir

## 📄 Licença

Este projeto foi desenvolvido como atividade acadêmica.

## 👨‍💻 Autor

Desenvolvido seguindo as especificações da atividade.

