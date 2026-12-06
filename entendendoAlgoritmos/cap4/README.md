# Capítulo 4 — Quicksort (Dividir para conquistar)

## Conceitos aprendidos

### Dividir para conquistar (D&C)

- **O que é:** Estratégia de resolução de problemas que quebra uma tarefa grande em subproblemas menores do mesmo tipo, resolve cada um e combina os resultados.
- **Como funciona:** Assim como na recursão, exige um **caso base** (geralmente um array vazio ou com 1 elemento, já trivial/ordenado) e um passo que **reduz o tamanho do problema** a cada chamada até alcançar o caso base.
- **Quando utilizar:** Quando o problema pode ser particionado em partes independentes ou menores sem perder a lógica central (ex.: soma recursiva de lista, contagem de itens, busca binária recursiva, ordenação).
- **Complexidade:** Depende de quantos subproblemas são gerados, do tamanho de cada parte e do custo para dividir/combinar (ex.: soma linear de array em $O(n)$, Quicksort médio em $O(n \log n)$).

### Quicksort

- **O que é:** Algoritmo de ordenação baseado na estratégia de dividir para conquistar que particiona o array em torno de um elemento escolhido como **pivô**.
- **Como funciona:** Escolhe um **pivô**, separa os elementos menores que ele para um lado e os maiores para o outro (particionamento), e aplica o Quicksort recursivamente nas sub-partes até atingir o caso base.
- **Quando utilizar:** Quando se deseja um algoritmo de ordenação rápido na prática para conjuntos maiores, com bom desempenho médio e baixo uso extra de memória (especialmente em implementações in-place).
- **Complexidade:** **Caso médio:** $O(n \log n)$; **Pior caso:** $O(n^2)$ (por exemplo, quando o pivô escolhido gera partições muito desequilibradas de forma consistente, como em arrays já ordenados/reversos com escolha ruim de pivô).

## Exemplos

- **Dividir para conquistar em exercícios:** Os arquivos `Exercicio01.java`, `Exercicio2.java` e `Exercicio03.java` exploram a quebra de problemas menores de forma recursiva antes/junto da lógica de ordenação.
- **Escolha do pivô no Quicksort:** Em `QuickSort.java`, o desempenho real depende de como o particionamento organiza os elementos em relação ao pivô e da profundidade das chamadas recursivas.

## Dúvidas

- Anote aqui links ou dúvidas específicas do capítulo.

**Revisar:**
- Definição do caso base em problemas recursivos com arrays.
- Impacto da escolha do pivô no particionamento e na transição entre $O(n \log n)$ e $O(n^2)$.