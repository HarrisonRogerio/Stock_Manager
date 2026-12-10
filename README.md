# Stock Manager

Stock Manager é um sistema de gerenciamento de estoque construído exclusivamente em Java, tendo como base sistemas de logística reais.

O projeto busca simular necessidades reais de gerenciamento, aplicando conhecimentos em programação, versionamento e boas práticas. É voltado para qualquer pessoa que tenha um empreendimento e necessite administrar a entrada e saída de produtos.

## Motivação

O sistema foi desenvolvido para aplicar meus conhecimentos em programação, ou seja, pôr em prática o que tenho aprendido, como também evoluir conforme for adquirindo mais experiência na criação de sistemas completos e eficazes.

A temática de gerenciamento e controle foi escolhida por estar em alta demanda atualmente. Por isso, um software que realiza a coordenação confiável e completa das mercadorias é um bom começo.

Durante as etapas de criação da plataforma, pretendo aprender e aplicar os conhecimentos adquiridos, empregando boas práticas, regras de negócio e escalabilidade.

## Funcionalidades

Atualmente, o usuário consegue:
- **Cadastrar** produtos
- **Listar** produtos
- **Remover** produtos

Essas 3 funcionalidades já estão ativas. A interação é feita pelo terminal, por meio de entradas textuais e numéricas.

## Limitações atuais

As limitações atuais ainda envolvem escalabilidade, repetição de código e reutilização no projeto.

## Conceitos Aplicados

Os conceitos que procurei ativamente pôr em prática no código foi:
    · Legibilidade: Utilizei indentações, nomeclatura claras de varáveis e Lógica consistente para que qualquer pessoa, tanto iniciante quanto profissional, consiga entender.
    · Linguagem de código universal: Nomeei variáveis e sintaxe na linguagem inglesa, por haver uma compreensão quase que universal, podendo ser entendida por qualquer um.
    · Validação: O software possui validações para cada entrada do usuário, fazendo o programa não dar erro inesperado, mantendo a segurança para o software quanto para o usuário.

## Tecnologias utilizadas

Lingaugem Java:
    Versão do JDK: 25.0.4.1

## Instalação e execução

### Requisitos

- **JDK 11 ou superior** (desenvolvido e testado no JDK 25.0.4.1)
- Terminal (PowerShell, CMD, Bash ou similar)

Para conferir sua versão:

```bash
java -version
```

### Passo a passo

1. Clone o repositório e entre na pasta:

```bash
git clone <https://github.com/HarrisonRogerio/Stock_Manager.git>
```

2. Compile o código:

```bash
javac Main.java
```

3. Execute o programa:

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

O estágio de desenvolvimento se apresenta como beta por enquanto, conforme o projeto avança, novas tecnologias vão ser utilizadas.

Com base em meus estudos, um conjunto de melhorias podem ser feitas no código fonte, principalmente no âmbito de DRY (ou, _Não Repita a si mesmo_ em português), onde a solução tem que se apresentar modularizada, fazendo com que o rastreio de bugs e comportamentos inesperados sejam otimizados.

O próximo objetivo do Projeto será a modularização eficaz.

## Autor

Harrison Rogério, estudante de Ciência da computação.

Onde pode me encontrar:
[Github](https://github.com/HarrisonRogerio)


> O projeto, em sua totalidade, desde o código fonte até o README foram feitos por mim. Uso de inteligência artificial apenas como ajuda cognitiva.