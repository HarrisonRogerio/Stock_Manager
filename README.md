# Stock Manager

Stock Manager é um sistema de gerenciamento de estoque construído exclusivamente em Java, tendo como inspiração necessidades reais de gerenciamento de estoque

O projeto busca simular necessidades reais de gerenciamento, aplicando conhecimentos em programação, versionamento e boas práticas. É voltado para qualquer pessoa que tenha um empreendimento e necessite administrar a entrada e saída de produtos.

## Motivação

O sistema foi desenvolvido para aplicar meus conhecimentos em programação, ou seja, por em prática o que tenho aprendido, como também evoluir conforme for adquirindo mais experiência na criação de sistemas completos e eficazes.

A temática de gerenciamento e controle foi escolhida por estar em alta demanda atualmente. Por isso, um software que realiza a coordenação confiável e completa das mercadorias é um bom começo.

Durante as etapas de criação da plataforma, pretendo aprender e aplicar os conhecimentos adquiridos, empregando boas práticas, regras de negócio e escalabilidade.

## Funcionalidades

Atualmente, o usuário consegue:
- **Cadastrar** produtos
- **Listar** produtos
- **Remover** produtos

Essas 3 funcionalidades já estão ativas. A interação é feita pelo terminal, por meio de entradas textuais e numéricas.


## Limitações atuais

| Limitações funcionais               | Limitações técnicas            |
| ----------------------------------- | ------------------------------ |
| Ausência de atualização de produtos | Repetição de código            |
| Ausência de pesquisa de produtos    | Baixa modularização            |
| Ausência de interface gráfica       | Dificuldade de reutilização     |
| Ausência de persistência de dados   | Separação de responsabilidades |

## Conceitos Aplicados

Os conceitos que procurei ativamente por em prática no código foram:

- Estruturas condicionais
- Estruturas de repetição
- Coleções (ArrayList)
- Manipulação de Strings
- Entrada de dados com `Scanner`
- Convenções de 
- Tratamento de exceções
## Tecnologias utilizadas

| Tecnologia | Finalidade                 |
| ---------- | -------------------------- |
| Java       | Linguagem de programação   |
| JDK        | Compilação e execução      |
| Git        | Controle de versão         |
| GitHub     | Hospedagem de código fonte |


## Instalação e execução

### Requisitos

- **JDK 25.0.4.1**
- Terminal (PowerShell, CMD, Bash ou similar)


Para conferir sua versão:

```bash
java -version
```

### Passo a passo

1. Clone o repositório:

```bash
git clone https://github.com/HarrisonRogerio/Stock_Manager.git
```

2. Entre na pasta:

```bash
cd Stock_Manager
```

3. Compile o código:

```bash
javac Main.java
```

4. Execute o programa:

```bash
java Main
```

### Uso

Ao iniciar, o menu é exibido no terminal. Digite o número da opção desejada:

| Opção | Ação |
|-------|------|
| 1 | Cadastrar produto |
| 2 | Listar produtos |
| 3 | Remover produto |
| 0 | Sair |
## Roadmap

- [x] Implementar menu interativo
- [x] Implementar cadastro de produtos
- [x] Implementar listagem de produtos
- [x] Implementar remoção de produtos
- [ ] Modularizar o código
- [ ] Implementar atualização de produtos
## Autor

Harrison Rogério, estudante de Ciência da Computação.

Onde pode me encontrar:
[GitHub](https://github.com/HarrisonRogerio)

## Notas

A versão atual, v0.0.1, se trata de um protótipo educacional.

