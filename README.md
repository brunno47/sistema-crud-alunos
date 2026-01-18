# 🎓 Sistema de Gerenciamento de Alunos (CRUD)

[![Java](https://img.shields.io/badge/Java-11-orange?style=flat-square&logo=java)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-red?style=flat-square&logo=apache-maven)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)](LICENSE)

Sistema completo de gerenciamento de alunos desenvolvido em Java com JDBC e MySQL, seguindo os padrões de projeto DAO e MVC. Este projeto demonstra habilidades em desenvolvimento backend, arquitetura de software e boas práticas de programação.

## 📋 Estrutura do Projeto

```
src/
├── main/
│   └── java/
│       └── com/
│           └── example/
│               ├── controller/  # Controller (MVC)
│               │   └── AlunoController.java
│               ├── dao/         # Data Access Object
│               │   └── AlunoDAO.java
│               ├── model/       # Model (MVC)
│               │   └── Aluno.java
│               ├── service/     # Camada de Serviço
│               │   └── AlunoService.java
│               ├── util/        # Utilitários
│               │   └── DatabaseConfig.java
│               ├── view/        # View (MVC)
│               │   └── AlunoView.java
│               └── Main.java
└── database/
    └── create_database.sql
```

## 🛠️ Tecnologias Utilizadas

- **Java 11**
- **MySQL 8.0**
- **JDBC**
- **Maven**
- **JUnit 4** (para testes)

## 📋 Pré-requisitos

1. **Java 11** ou superior instalado
2. **MySQL Server** instalado e rodando
3. **Maven** instalado
4. IDE de sua preferência (IntelliJ, Eclipse, etc.)

## 🚀 Como Executar

### Pré-requisitos
- Java 11+ instalado
- MySQL Server 8.0+ rodando
- Maven 3.6+ instalado

### Passo 1: Clonar o Repositório
```bash
git clone https://github.com/brunno47/sistema-crud-alunos.git
cd sistema-crud-alunos
```

### Passo 2: Configurar Banco de Dados
```bash
mysql -u root -p < database/create_database.sql
```

### Passo 3: Executar a Aplicação
```bash
mvn clean compile exec:java -Dexec.mainClass="com.example.Main"
```

## 🎯 Destaques Técnicos

- **Arquitetura Limpa**: Separação clara de responsabilidades com MVC
- **Padrão DAO**: Isolamento completo da camada de dados
- **Validações Robustas**: Tratamento de erros e validações de entrada
- **Gerenciamento de Recursos**: Uso correto de try-with-resources
- **Interface Intuitiva**: Menu console amigável e responsivo

## 📱 Funcionalidades

O sistema oferece as seguintes operações CRUD:

1. **Cadastrar Aluno** - Inserir novos alunos no sistema
2. **Listar Alunos** - Visualizar todos os alunos cadastrados
3. **Buscar Aluno** - Encontrar aluno por ID
4. **Atualizar Aluno** - Modificar dados de um aluno existente
5. **Excluir Aluno** - Remover aluno do sistema
6. **Sair** - Encerrar a aplicação

## 🏗️ Padrões de Projeto Implementados

### MVC (Model-View-Controller)

- **Model**: `Aluno.java` - Representa os dados do aluno
- **View**: `AlunoView.java` - Interface com o usuário (console)
- **Controller**: `AlunoController.java` - Lógica de controle entre Model e View

### DAO (Data Access Object)

- `AlunoDAO.java` - Isola a lógica de acesso ao banco de dados
- Encapsula todas as operações SQL
- Facilita manutenção e testes

### Camada de Serviço

- `AlunoService.java` - Contém regras de negócio
- Validações de dados
- Tratamento de erros

## 📊 Estrutura do Banco de Dados

### Tabela: alunos

| Campo | Tipo | Descrição |
|-------|------|-----------|
| id | INT AUTO_INCREMENT | Chave primária |
| nome | VARCHAR(100) NOT NULL | Nome do aluno |
| email | VARCHAR(100) UNIQUE NOT NULL | Email único |
| idade | INT NOT NULL | Idade do aluno |
| data_cadastro | TIMESTAMP DEFAULT CURRENT_TIMESTAMP | Data de cadastro |

## 🔧 Validações Implementadas

- Nome não pode ser vazio
- Email deve ser válido e único
- Idade deve estar entre 1 e 120 anos
- ID deve ser positivo para buscar/atualizar/excluir
- Verificação de existência de aluno antes de operações

## 🧪 Testes

Para executar os testes:

```bash
mvn test
```

## 📝 Exemplo de Uso

Ao executar a aplicação, você verá o menu:

```
=== SISTEMA DE GERENCIAMENTO DE ALUNOS ===
1. Cadastrar aluno
2. Listar todos os alunos
3. Buscar aluno por ID
4. Atualizar aluno
5. Excluir aluno
6. Sair
Escolha uma opção:
```

## 🐛 Troubleshooting

### Erro de Conexão
- Verifique se o MySQL está rodando
- Confirme usuário e senha em `DatabaseConfig.java`
- Verifique se o banco `escola` foi criado

### Erro de Compilação
- Certifique-se de ter Java 11+
- Execute `mvn clean compile` para limpar e recompilar

### Driver não encontrado
- As dependências do Maven devem baixar automaticamente
- Se necessário, execute `mvn dependency:resolve`

## 🤝 Contribuições

Sinta-se à vontade para forkar o projeto e sugerir melhorias! Este é um projeto educativo aberto a contribuições.

## 📄 Licença

Este projeto está licenciado sob a Licença MIT - veja o arquivo [LICENSE](LICENSE) para detalhes.

## 👨‍💻 Sobre o Desenvolvedor

Desenvolvido por **[@brunno47](https://github.com/brunno47)** - Desenvolvedor Java apaixonado por criar soluções robustas e bem estruturadas. Este projeto demonstra competências em:

- Desenvolvimento Backend com Java
- Design Patterns e Arquitetura de Software
- Banco de Dados Relacionais
- Boas Práticas de Programação
- Versionamento com Git

---

⭐ **Se este projeto foi útil para seus estudos, deixe uma estrela!**
