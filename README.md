# 🎮 GameStore

Sistema web de gerenciamento administrativo para uma loja de jogos digitais, desenvolvido como projeto acadêmico utilizando Java e Spring Boot.

O GameStore centraliza o gerenciamento de jogos, clientes, vendas e estoque em uma única aplicação, oferecendo uma interface intuitiva e um dashboard para acompanhar os resultados da loja.

## ✨ Funcionalidades

- **Dashboard:** indicadores gerais, gráficos de vendas e faturamento.
- **Gerenciamento de jogos:** cadastro, consulta, edição e exclusão.
- **Gerenciamento de clientes:** cadastro, consulta, edição e exclusão.
- **Controle de estoque:** atualização automática após vendas aprovadas e alertas de estoque baixo.
- **Registro de vendas:** possibilidade de adicionar diferentes jogos e quantidades em uma mesma venda.
- **Simulação de pagamento:** simulação de aprovações e recusas.
- **Histórico de vendas:** consulta das operações realizadas e seus respectivos status.
- **Interface responsiva:** adaptação para desktop, tablets e dispositivos móveis.

## 🛠️ Tecnologias utilizadas

| Tecnologia | Utilização |
|---|---|
| Java 17 | Linguagem de programação |
| Spring Boot | Framework backend |
| Thymeleaf | Integração entre backend e páginas HTML |
| HTML5 | Estrutura das páginas |
| CSS3 | Estilização e responsividade |
| JavaScript | Interatividade e gráficos |
| MySQL | Banco de dados |
| Spring Data JPA | Persistência e acesso aos dados |
| Maven | Gerenciamento de dependências |

## 📊 Dashboard

O sistema apresenta indicadores e gráficos para acompanhar a quantidade de vendas aprovadas e o faturamento ao longo dos últimos seis meses.

## 🔐 Regras de negócio

- Apenas vendas aprovadas atualizam o estoque.
- Vendas recusadas não alteram a quantidade disponível.
- O faturamento considera somente vendas aprovadas.
- O sistema apresenta alertas para jogos sem estoque ou com poucas unidades disponíveis.
- Os pagamentos são simulados, sem integração com instituições financeiras reais.

## ⚙️ Como executar o projeto

### Pré-requisitos

- JDK 17
- MySQL
- Maven
- IDE de sua preferência, como VS Code ou IntelliJ IDEA.

### 1. Clone o repositório

```bash
git clone https://github.com/CaueSenaa/gamestore.git
```

### 2. Acesse a pasta do projeto

```bash
cd gamestore
```

### 3. Configure o banco de dados

Crie um banco de dados MySQL chamado `gamestore`.

```sql
CREATE DATABASE gamestore;
```

Configure as credenciais do banco por meio das variáveis de ambiente utilizadas pela aplicação. A senha deve ser fornecida pela variável `DB_PASSWORD`.

### 4. Execute a aplicação

```bash
./mvnw spring-boot:run
```

No Windows, também é possível utilizar:

```bash
mvnw.cmd spring-boot:run
```

### 5. Acesse no navegador

```text
http://localhost:8080
```

## 🎯 Objetivo do projeto

O GameStore foi desenvolvido com o objetivo de aplicar conhecimentos de programação orientada a objetos, desenvolvimento web, integração com banco de dados, operações CRUD e regras de negócio utilizando o ecossistema Spring.

O projeto também representa uma etapa prática da minha formação em Análise e Desenvolvimento de Sistemas.

## 👨‍💻 Desenvolvedor

**Cauê Sena**

Estudante de Análise e Desenvolvimento de Sistemas.

- GitHub: [CaueSenaa](https://github.com/CaueSenaa)

---

*Projeto acadêmico desenvolvido para fins de aprendizado e portfólio.*
