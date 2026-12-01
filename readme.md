# Nossa Estante 📚

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-backend-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-database-blue)

## Sumário

- [Sobre o projeto](#sobre-o-projeto)
- [Objetivo](#objetivo)
- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Modelagem de dados](#modelagem-de-dados)
- [Diagrama de classes](#diagrama-de-classes)
- [Requisitos funcionais](#requisitos-funcionais)
- [Requisitos não funcionais](#requisitos-não-funcionais)
- [Testes](#testes)
- [Inspirações](#inspirações)
- [Como executar](#como-executar)
- [Status do projeto](#status-do-projeto)
- [Autor](#autor)

## Sobre o projeto

O **Nossa Estante** é uma aplicação backend com proposta de rede social literária, onde leitores podem criar e participar de estantes compartilhadas, registrar livros, publicar resenhas e acompanhar as contribuições de outros membros.

A plataforma também contará com um sistema de gamificação, incentivando a participação dos usuários por meio de pontos, níveis e rankings dentro das comunidades de leitura.

O projeto está sendo desenvolvido como parte dos meus estudos em Java e Spring Boot, com foco na construção de uma aplicação organizada, testável e próxima das práticas utilizadas no desenvolvimento backend profissional.

## Objetivo

O objetivo do projeto é proporcionar um espaço para que leitores compartilhem suas experiências literárias, descubram novas leituras e acompanhem suas contribuições dentro de uma comunidade.

Cada usuário poderá participar de múltiplas estantes, mantendo uma pontuação individual em cada comunidade. Dessa forma, será possível acompanhar seu progresso e comparar seu desempenho entre diferentes grupos de leitura.

## Funcionalidades

### Implementadas

- [x] Criação de estantes compartilhadas.
- [x] Geração e consulta de estantes por código de convite.
- [x] Listagem de estantes.
- [x] Validação de códigos de convite duplicados.
- [x] Persistência de estantes utilizando PostgreSQL.
- [x] Testes unitários de serviços utilizando JUnit 5 e Mockito.

### Planejadas

- [ ] Cadastro e autenticação de usuários.
- [ ] Participação de usuários em múltiplas estantes.
- [ ] Cadastro e consulta de livros.
- [ ] Publicação de resenhas e avaliações.
- [ ] Cálculo da média de avaliações dos livros.
- [ ] Sistema de XP e níveis por estante.
- [ ] Ranking de membros por comunidade.
- [ ] Validação de dados e tratamento padronizado de erros.
- [ ] Documentação interativa da API.

## Tecnologias

### Utilizadas atualmente

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- PostgreSQL
- Maven
- JUnit 5
- Mockito
- BCrypt
- Git e GitHub

### Planejadas para etapas futuras

- Spring Security
- Docker e Docker Compose
- Swagger / OpenAPI
- Flyway
- Testcontainers
- GitHub Actions

## Arquitetura

O projeto utiliza uma **arquitetura em camadas**, organizada como um monólito modular.

A aplicação é dividida em responsabilidades específicas, facilitando a manutenção, os testes e a evolução do sistema.

### Fluxo da aplicação

```mermaid
flowchart TD
    A[Cliente HTTP] --> B[Controller]
    B --> C[Service]
    C --> D[Repository]
    D --> E[(PostgreSQL)]
```

### Responsabilidades

| Camada | Responsabilidade |
|---|---|
| Controller | Receber requisições HTTP e retornar respostas |
| Service | Implementar regras de negócio |
| Repository | Acessar e persistir dados |
| Model | Representar as entidades do domínio |
| DTO | Definir os dados recebidos e enviados pela API |
| Config | Centralizar configurações da aplicação |
| Exception | Tratar erros de forma padronizada |

Os controllers não devem concentrar regras de negócio. Essas responsabilidades ficam nos services, enquanto o acesso ao banco é realizado pelos repositories.

## Modelagem de dados

A modelagem abaixo representa a estrutura conceitual planejada para o sistema. Algumas entidades e relacionamentos ainda serão implementados.

### Diagrama entidade-relacionamento

```mermaid
erDiagram
    USUARIO ||--o{ MEMBRO_ESTANTE : participa
    ESTANTE ||--o{ MEMBRO_ESTANTE : possui
    ESTANTE ||--o{ ESTANTE_LIVRO : contem
    LIVRO ||--o{ ESTANTE_LIVRO : aparece_em
    MEMBRO_ESTANTE ||--o{ RESENHA : publica
    ESTANTE_LIVRO ||--o{ RESENHA : recebe

    USUARIO {
        bigint id PK
        string nome
        string email UK
        string senha_hash
    }

    ESTANTE {
        bigint id PK
        string nome
        string codigo_convite UK
        timestamp data_criacao
    }

    MEMBRO_ESTANTE {
        bigint id PK
        bigint usuario_id FK
        bigint estante_id FK
        int xp
        int nivel
        timestamp data_entrada
    }

    LIVRO {
        bigint id PK
        string titulo
        string autor
        string isbn
        string capa
    }

    ESTANTE_LIVRO {
        bigint id PK
        bigint estante_id FK
        bigint livro_id FK
        timestamp data_adicao
    }

    RESENHA {
        bigint id PK
        bigint membro_estante_id FK
        bigint estante_livro_id FK
        string titulo
        string descricao
        int nota
        timestamp data_criacao
        timestamp data_atualizacao
    }
```

### USUARIO

| Campo | Descrição |
|---|---|
| id | Identificador do usuário |
| nome | Nome do usuário |
| email | E-mail único |
| senha_hash | Senha armazenada de forma criptografada |

### ESTANTE

| Campo | Descrição |
|---|---|
| id | Identificador da estante |
| nome | Nome da estante |
| codigo_convite | Código único para entrada |
| data_criacao | Data de criação |

### MEMBRO_ESTANTE

Representa a participação de um usuário em uma estante.

| Campo | Descrição |
|---|---|
| id | Identificador da participação |
| usuario_id | Usuário participante |
| estante_id | Estante da participação |
| xp | Pontuação do usuário naquela estante |
| nivel | Nível do usuário naquela estante |
| data_entrada | Data de entrada na comunidade |

A entidade `MembroEstante` permite que um usuário participe de várias estantes e tenha pontuações diferentes em cada uma.

### LIVRO

| Campo | Descrição |
|---|---|
| id | Identificador do livro |
| titulo | Título |
| autor | Autor |
| isbn | Identificador ISBN, quando disponível |
| capa | Referência à imagem da capa |

### ESTANTE_LIVRO

Representa a presença de um livro em uma estante.

| Campo | Descrição |
|---|---|
| id | Identificador do relacionamento |
| estante_id | Estante onde o livro está |
| livro_id | Livro adicionado |
| data_adicao | Data em que foi adicionado |

Um livro não poderá ser duplicado dentro da mesma estante.

### RESENHA

| Campo | Descrição |
|---|---|
| id | Identificador da resenha |
| membro_estante_id | Membro que publicou |
| estante_livro_id | Livro avaliado naquela estante |
| titulo | Título da resenha |
| descricao | Conteúdo da resenha |
| nota | Avaliação atribuída |
| data_criacao | Data de publicação |
| data_atualizacao | Data da última atualização |

A média de avaliações e a quantidade de resenhas serão calculadas a partir das resenhas cadastradas, evitando armazenar informações duplicadas.

## Diagrama de classes

```mermaid
classDiagram
    direction TB

    class Usuario {
        -Long id
        -String nome
        -String email
        -String senha
    }

    class Estante {
        -Long id
        -String nome
        -String codigoConvite
        -LocalDateTime dataCriacao
    }

    class MembroEstante {
        -Long id
        -Usuario usuario
        -Estante estante
        -Integer xp
        -Integer nivel
        -LocalDateTime dataEntrada
    }

    class Livro {
        -Long id
        -String titulo
        -String autor
        -String isbn
        -String capa
    }

    class EstanteLivro {
        -Long id
        -Estante estante
        -Livro livro
        -LocalDateTime dataAdicao
    }

    class Resenha {
        -Long id
        -MembroEstante membroEstante
        -EstanteLivro estanteLivro
        -String titulo
        -String descricao
        -Integer nota
        -LocalDateTime dataCriacao
        -LocalDateTime dataAtualizacao
    }

    MembroEstante "*" --> "1" Usuario
    MembroEstante "*" --> "1" Estante
    EstanteLivro "*" --> "1" Estante
    EstanteLivro "*" --> "1" Livro
    Resenha "*" --> "1" MembroEstante
    Resenha "*" --> "1" EstanteLivro
```

### Relacionamentos

- Um usuário pode participar de várias estantes.
- Uma estante pode possuir vários membros.
- Uma estante pode conter vários livros.
- Um livro pode estar presente em várias estantes.
- Um membro pode publicar resenhas dos livros disponíveis na estante.
- Cada resenha pertence a um membro e a um livro dentro de uma estante.

## Requisitos funcionais

| Código | Requisito |
|---|---|
| RF01 | Permitir o cadastro de usuários |
| RF02 | Garantir que cada e-mail seja único |
| RF03 | Permitir autenticação de usuários |
| RF04 | Permitir a criação de estantes compartilhadas |
| RF05 | Gerar código de convite para estantes |
| RF06 | Permitir entrada em estantes por código de convite |
| RF07 | Permitir que usuários participem de múltiplas estantes |
| RF08 | Permitir adicionar livros às estantes |
| RF09 | Impedir livros duplicados na mesma estante |
| RF10 | Permitir publicação de resenhas e avaliações |
| RF11 | Permitir consulta aos livros e resenhas de uma estante |
| RF12 | Calcular média e quantidade de avaliações |
| RF13 | Conceder XP por contribuições dos usuários |
| RF14 | Manter XP e nível individual por estante |
| RF15 | Exibir ranking dos membros de uma estante |

## Requisitos não funcionais

| Código | Requisito |
|---|---|
| RNF01 | Desenvolver a aplicação utilizando Java e Spring Boot |
| RNF02 | Disponibilizar funcionalidades por meio de uma API REST |
| RNF03 | Utilizar PostgreSQL como banco de dados |
| RNF04 | Armazenar senhas utilizando hash seguro, como BCrypt |
| RNF05 | Manter responsabilidades separadas entre as camadas |
| RNF06 | Implementar testes automatizados para regras de negócio |
| RNF07 | Validar dados recebidos pela API |
| RNF08 | Utilizar códigos HTTP adequados para as respostas |
| RNF09 | Documentar instruções de configuração e execução |
| RNF10 | Manter código organizado e versionado com Git |
| RNF11 | Não versionar senhas ou informações sensíveis |

## Testes

O projeto utiliza testes automatizados para verificar o comportamento das regras de negócio e reduzir erros durante o desenvolvimento.

### Testes unitários

Utilizam JUnit 5 e Mockito para testar classes isoladamente.

Exemplos:

- Verificar criação de estantes.
- Impedir códigos de convite duplicados.
- Validar busca por código de convite.
- Verificar regras de cadastro de usuários.
- Testar regras de XP e níveis.

### Testes de integração

Planejados para verificar a integração entre componentes da aplicação, incluindo services, repositories e banco de dados.

Tecnologias previstas:

- `@SpringBootTest`
- MockMvc
- Testcontainers

### Testes da API

As rotas serão verificadas por meio de requisições HTTP, validando:

- Código de status.
- Corpo da resposta.
- Validação de dados.
- Comportamento em situações de erro.

## Inspirações

O projeto utiliza como referências plataformas de leitura e comunidades literárias:

- [Skoob](https://www.skoob.com.br/) — organização de leituras, estantes virtuais e resenhas.
- [Goodreads](https://www.goodreads.com/) — acompanhamento de livros, avaliações e interação entre leitores.
- [The StoryGraph](https://thestorygraph.com/) — estatísticas de leitura, clubes e atividades compartilhadas.

### Diferencial do Nossa Estante

A proposta é combinar estantes compartilhadas por convite com uma experiência comunitária mais próxima de pequenos grupos de leitura.

Cada membro poderá desenvolver seu progresso individual dentro de diferentes comunidades, acumulando XP e níveis específicos por estante.

## Como executar

As instruções de configuração do ambiente e execução serão adicionadas conforme a estrutura da aplicação e as configurações de banco de dados forem consolidadas.

A aplicação utiliza Maven e PostgreSQL.

> [!WARNING]
> Não compartilhe ou versione senhas reais do banco de dados. Utilize variáveis de ambiente ou configurações locais não versionadas.

## Status do projeto

🚧 Em desenvolvimento

O projeto está sendo construído gradualmente, começando pela estrutura backend, persistência de dados, serviços e testes automatizados.

As funcionalidades serão adicionadas conforme a evolução da implementação.

## Autor

Desenvolvido por **Pedro Henrique** como projeto de estudo e portfólio backend Java.