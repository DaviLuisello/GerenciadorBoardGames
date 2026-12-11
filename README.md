# 🎲 Gerenciador de Coleção de Board Games e Empréstimos

Sistema desenvolvido em **Java** aplicando conceitos de **Programação Orientada a Objetos (POO)** para organizar uma coleção pessoal de jogos de tabuleiro (*board games*), filtrar opções ideais conforme a quantidade de jogadores reunidos e controlar o histórico de empréstimos entre amigos.

---

## 📋 Funcionalidades

* **Catálogo de Jogos:** Cadastro de board games com ID único, nome, faixa de jogadores suportada (mínimo e máximo) e tempo médio de partida.
* **Filtro Inteligente por Mesa:** Busca rápida de jogos disponíveis que comportam exatamente o número de participantes presentes.
* **Controle de Empréstimos:** Registro de retirada e devolução de jogos com cálculo automático de dias em posse do amigo (`java.time.LocalDate` e `ChronoUnit`).
* **Tratamento de Regras de Negócio:** Uso de exceção personalizada (`JogoIndisponivelException`) para impedir empréstimos duplicados ou devoluções inválidas.
* **Persistência Local (CSV):** Exportação e carregamento automático da coleção e do histórico de movimentações em arquivos `.csv`.

---

## 🏗️ Arquitetura do Projeto

O projeto foi estruturado em camadas para separar responsabilidades de domínio, tratamento de erros, regras de negócio e interface com o usuário:

```text
GerenciadorBoardGames/
└── src/
    ├── model/
    │   ├── Jogo.java                         # Entidade do jogo, validações e serialização CSV
    │   └── Emprestimo.java                   # Registro de movimentação e cálculo de prazo
    ├── exception/
    │   └── JogoIndisponivelException.java    # Exceção de domínio para controle de status
    ├── service/
    │   └── ColecaoService.java               # Regras de negócio, filtros com Streams e I/O CSV
    └── app/
        └── Main.java                         # Interface interativa via terminal (CLI)

        ---

## 🛠️ Tecnologias e Conceitos Aplicados

* **Linguagem:** Java (JDK 17+)
* **Programação Orientada a Objetos:** Encapsulamento, validação defensiva em construtores, exceções customizadas e serialização textual.
* **APIs Nativas do Java:**
  * `java.time` (`LocalDate`, `DateTimeFormatter`, `ChronoUnit`)
  * `java.util.stream` e `Collections` (`List`, `Optional`)
  * `java.nio.file` (leitura e escrita em arquivos CSV)

---

## 📌 Roadmap de Desenvolvimento

- [x] **Etapa 1:** Modelagem das classes de domínio (`Jogo`, `Emprestimo`) e exceção customizada (`JogoIndisponivelException`).
- [ ] **Etapa 2:** Implementação da camada de serviço (`ColecaoService`) com buscas e filtros via Java Streams.
- [ ] **Etapa 3:** Persistência de dados em arquivos `.csv`.
- [ ] **Etapa 4:** Menu interativo no console (`Main.java`).

---

## 🚀 Como Executar

### Pré-requisitos
* Ter o **JDK (Java Development Kit)** instalado na máquina.

### Clonando e compilando o projeto
```bash
git clone [https://github.com/DaviLuisello/GerenciadorBoardGames.git](https://github.com/DaviLuisello/GerenciadorBoardGames.git)
cd GerenciadorBoardGames/src
javac app/Main.java
java app.Main

## Autor

**Davi Luisello Leão Dias Vianna**  
Estudante de Engenharia de Software na Universidade de Brasília (UnB — FCTE)

* **LinkedIn:** [linkedin.com/in/davi-luisello-77a7093a9](https://www.linkedin.com/in/davi-luisello-77a7093a9/)
* **GitHub:** [github.com/DaviLuisello](https://github.com/DaviLuisello)
* **E-mail:** davileaovianna@gmail.com