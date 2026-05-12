# Conteúdo do README formatado para a Etapa I
content = """# Sistema de Interação Evolutivo (SIE) - Etapa I

Este repositório contém a primeira fase do projeto **SIE**, focada na implementação do padrão de projeto **Mediator** dentro de um contexto de jogo medieval (Skyrim).

## 👤 Desenvolvedor
**Alex Farias de Abreu Nabo**

## 🎯 Objetivo da Etapa I
O objetivo fundamental desta etapa foi estabelecer as bases de um sistema de interface universal e desacoplado. Utilizando o padrão **Mediator**, garantimos que os componentes de interface (UI) não comuniquem diretamente entre si, delegando toda a lógica de coordenação a um objeto centralizador.

## ⚔️ Contexto: Forja de Whiterun (Skyrim)
Simulamos a interação entre um jogador e um ferreiro. O sistema gere a seleção de itens e a validação de transações baseadas em **Septims** (ouro), preparando o terreno para evoluções comportamentais mais complexas.

## 🏗️ Arquitetura
A arquitetura baseia-se no desacoplamento total dos componentes através do padrão **Mediator**:

* **MediatorLoja (Interface):** Define o contrato de comunicação. Todos os componentes comunicam através desta abstração.
* **ComponenteUI (Classe Abstrata):** Garante que cada elemento da interface possua uma referência para o mediador, promovendo a inversão de dependência.
* **FerreiroMediator (Mediador Concreto):** Atua como o "cérebro" da loja. Ele coordena a lógica de negócio: valida saldos, autoriza compras e atualiza o estado dos componentes.

### Componentes Implementados
* **ListaItens:** Notifica o mediador sobre a seleção de mercadorias.
* **DisplaySeptims:** Gere o saldo de ouro do jogador, alterando-o apenas sob comando do mediador.
* **BotaoComprar:** Componente de ação cujo estado (habilitado/desabilitado) é controlado externamente pelo mediador com base nas regras de negócio.

## 🔄 Fluxo de Lógica
1.  **Seleção:** O jogador seleciona um item na lista.
2.  **Notificação:** A lista avisa o mediador: "Item X foi selecionado".
3.  **Avaliação:** O mediador verifica se o saldo no display de ouro é suficiente para o preço do item.
4.  **Habilitação:** Se validado, o mediador envia um comando para habilitar o botão de compra.
5.  **Execução:** Ao clicar no botão, o mediador processa a dedução do ouro e finaliza a entrega do item.

## 🛠️ Princípios de Engenharia Aplicados
* **Single Responsibility Principle (SRP):** Os componentes de UI focam apenas na sua representação e estado, enquanto o Mediador foca exclusivamente na coordenação.
* **Dependency Inversion Principle (DIP):** Os componentes dependem da interface do Mediador, facilitando a evolução para as eras seguintes (RDR2 e Cyberpunk) sem alterar o código dos componentes base.
* **Baixo Acoplamento:** Nenhum componente conhece a existência do outro, reduzindo o risco de efeitos colaterais em futuras alterações.

## 🚀 Próxima Etapa
A estrutura aqui criada será herdada na **Etapa II (Red Dead Redemption II)**, onde introduziremos o **Sistema de Honra**. A flexibilidade do Mediator permitirá que a nova lógica moral influencie as compras sem necessidade de modificar as classes `ListaItens` ou `BotaoComprar`.
"""

# Escrita do ficheiro
with open("README-Etapa-I.md", "w", encoding="utf-8") as f:
    f.write(content)