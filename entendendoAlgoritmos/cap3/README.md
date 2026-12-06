# Capítulo 3 — Recursão

## Conceitos aprendidos

### Recursão

- **O que é:** Técnica em que uma função chama a si mesma para resolver um problema dividindo-o em instâncias menores até chegar a uma condição de parada.
- **Como funciona:** Exige dois elementos obrigatórios: o **caso base** (condição de parada que encerra as chamadas e evita loop infinito / `StackOverflowError`) e o **caso recursivo** (chamada da função com uma entrada menor ou mais próxima do caso base).
- **Quando utilizar:** Quando o problema tem estrutura naturalmente recursiva (como árvores, grafos, algoritmos de dividir para conquistar ou percursos aninhados) e a profundidade da pilha é segura.
- **Complexidade:** Depende do número de chamadas e do custo por chamada — por exemplo, fatorial linear ou contagem simples costuma ser $O(n)$ em tempo e $O(n)$ em espaço na pilha de chamadas; recursões ramificadas sem cache (como Fibonacci ingênuo) podem chegar a $O(2^n)$.

### Pilha (Call Stack / Estrutura LIFO)

- **O que é:** Estrutura linear do tipo **LIFO** (*Last In, First Out* — o último a entrar é o primeiro a sair), usada tanto como conceito de estrutura de dados quanto pelo runtime para gerenciar chamadas de função.
- **Como funciona:** Novas chamadas ou elementos entram no topo (`push`) e só saem do topo (`pop`). Na recursão, cada chamada pendente fica salva na pilha de chamadas até as chamadas internas retornarem.
- **Quando utilizar:** Quando você precisa desfazer ações, rastrear escopos/chamadas aninhadas ou modelar fluxos onde o último item adicionado deve ser resolvido primeiro.
- **Complexidade:** Inserção (`push`), remoção (`pop`) e consulta do topo (`peek`) costumam ser $O(1)$ em tempo.

## Exemplos

- **Caso base vs. caso recursivo:** Sem caso base (ou caso base inalcançável), a pilha de chamadas cresce até estourar o limite de memória (`StackOverflowError` em Java).
- **Relação com seus arquivos em `cap3`:** `pilha.java` / `PilhaCamadas.java` exploram o comportamento em camadas/pilha, enquanto `recursividade.java` e `PilhaComRecursao.java` mostram como chamadas recursivas se apoiam na pilha.

## Dúvidas

- Anote aqui links ou dúvidas específicas do capítulo.

## Resumo do capítulo

Entendi que a recursão depende de um caso base bem definido e de um caso recursivo que avança em direção a ele, e que a pilha (LIFO) sustenta o encadeamento das chamadas de função até o retorno final.

**Revisar:**
- Condição de parada (`caso base`) para não gerar recursão infinita.
- Custo de memória na pilha de chamadas em recursões profundas e padronização dos nomes de arquivos (`Pilha.java`, `Recursividade.java`).