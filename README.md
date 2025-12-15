## 1. Visão geral

Este projeto consiste no desenvolvimento de um **Sistema de Estacionamento**, cujo objetivo é gerenciar a entrada e saída de veículos, controlar vagas disponíveis e calcular o valor a ser pago conforme o tempo de permanência.

O sistema possui um **domínio minimamente rico**, envolvendo conceitos como veículos, clientes, vagas, tickets e regras específicas para diferentes tipos de veículos (carro e moto). Dessa forma, ele permite a aplicação prática dos **fundamentos de Programação Orientada a Objetos (POO)** estudados na disciplina.

O foco do projeto está na **qualidade da modelagem orientada a objetos**, com responsabilidades bem distribuídas entre as classes, uso de abstrações, herança, interfaces e polimorfismo. A interface com o usuário é simples, baseada em menu no console, priorizando a clareza da lógica e da estrutura do código.

---

## 2. Funcionalidades principais

O sistema implementa as seguintes funcionalidades:

- Entrada de veículos (carro ou moto);
- Associação do veículo a um cliente;
- Controle de vagas separadas por tipo de veículo;
- Listagem de todas as vagas, exibindo:
  - número da vaga;
  - tipo da vaga;
  - status (livre ou ocupada);
  - nome do cliente e placa do veículo (quando ocupada);
- Listagem apenas das vagas livres;
- Saída de veículo, com:
  - liberação da vaga;
  - cálculo do valor final a ser pago;
- Tratamento de erros, como tentativa de estacionar sem vagas disponíveis.

---

## 3. Principais classes e responsabilidades

- **Cliente**  
  Representa o cliente do estacionamento, armazenando seu nome.

- **Veiculo (classe abstrata)**  
  Representa um veículo genérico, contendo a placa e definindo o contrato para cálculo do valor.

- **Carro / Moto**  
  Especializações da classe `Veiculo`, cada uma com sua própria regra de cálculo de valor por hora.

- **Vaga**  
  Representa uma vaga do estacionamento, associando um tipo de vaga (carro ou moto), um cliente e um veículo.

- **Ticket**  
  Responsável por calcular o valor a ser pago com base no veículo e no tempo de permanência.

- **Estacionamento**  
  Classe de serviço que gerencia as vagas, controlando entrada, saída, disponibilidade e listagens.

- **Main**  
  Classe principal que funciona como ponto de entrada do sistema, exibindo o menu e orquestrando o fluxo da aplicação.

---

## 4. Aplicação dos conceitos de POO

### 4.1 Herança

A herança é utilizada na hierarquia de veículos:

- `Veiculo` (classe abstrata)
- `Carro` e `Moto` (subclasses)

Essas classes herdam atributos e comportamentos comuns e especializam o cálculo do valor.

---

### 4.2 Polimorfismo

O polimorfismo ocorre no cálculo do valor do ticket. O sistema utiliza referências do tipo `Veiculo`, que em tempo de execução podem se referir a um `Carro` ou a uma `Moto`.

O método `calcularValor(long horas)` é chamado de forma polimórfica, executando a implementação correta conforme o tipo concreto do veículo.

---

### 4.3 Interface

A interface `Cobravel` define um contrato para objetos que possuem valor a ser calculado.  
A classe abstrata `Veiculo` implementa essa interface, garantindo que todas as subclasses forneçam uma implementação do método de cálculo.

---

### 4.4 Composição e agregação

O projeto utiliza composição e agregação em diversos pontos, como:

- `Estacionamento` possui uma coleção (`List<Vaga>`) de vagas;
- `Vaga` mantém referências para um `Cliente` e um `Veiculo`;
- `Ticket` está associado a um `Veiculo`.

Essas relações representam corretamente o domínio do problema.

---

### 4.5 Sobrecarga de métodos

O sistema utiliza sobrecarga no método de listagem de vagas:

- `listarVagas()`
- `listarVagas(boolean apenasLivres)`

Ambos possuem o mesmo nome, porém com parâmetros diferentes e comportamentos adequados ao domínio.

---

### 4.6 Organização e método main

A classe `Main` contém o método `public static void main(String[] args)`, funcionando como ponto de entrada da aplicação.

Ela é responsável apenas por:
- exibir o menu;
- ler as opções do usuário;
- chamar os métodos das classes de serviço;
- tratar exceções de alto nível.

As regras de negócio ficam concentradas nas classes de domínio e de serviço, mantendo a `main` simples e organizada, atuando apenas como um **orquestrador do fluxo do sistema**.

---

## 5. Considerações finais

O projeto atende a todos os requisitos propostos, aplicando corretamente os conceitos fundamentais de Programação Orientada a Objetos. A modelagem escolhida permite fácil manutenção, extensibilidade e compreensão do código, cumprindo o objetivo pedagógico da disciplina.
