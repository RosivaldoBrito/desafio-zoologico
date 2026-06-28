#  Sistema Zoológico (Desafio Técnico)

Projeto desenvolvido para validação de lógica de programação e arquitetura Java.

##  Soluções Implementadas
- **Modelagem de Entidades:** Classe `Animal` isolada da aplicação principal.
- **Estruturas de Dados:** Substituição de Enumerações por `Array` dinâmico (`String[]`) para permitir múltiplas ações flexíveis por animal (ex: Voar e Caminhar).
- **Tratamento de Exceções:** Uso de `try/catch` para capturar `InputMismatchException`, blindando o Scanner contra quebras de tipo (letras no lugar do peso).
- **Controle de Fluxo:** Menu interativo principal e sub-menu de ações utilizando laços `while`. Bloqueio de ações não habilitadas (Programação Defensiva).