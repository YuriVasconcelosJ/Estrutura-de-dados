# Capítulo 1 — Introdução aos algoritmos

## Conceitos aprendidos

### Notação Big O

- **O que é:** Forma de medir como o número de operações de um algoritmo cresce conforme o tamanho da entrada ($n$) aumenta, focando no ritmo de crescimento em vez de tempo em segundos.
- **Como funciona:** Analisa o comportamento do algoritmo à medida que $n$ cresce (normalmente avaliando o pior caso) e descarta constantes e termos de menor impacto para mostrar a taxa de crescimento dominante.
- **Quando utilizar:** Para comparar a escalabilidade de dois algoritmos quando a entrada cresce bastante.
- **Complexidades comuns vistas aqui:** $O(\log n)$, $O(n)$, $O(n \log n)$, $O(n^2)$.

### Pesquisa binária

- **O que é:** Algoritmo de busca eficiente que descarta metade dos elementos restantes a cada passo.
- **Como funciona:** Em uma coleção ordenada, compara o valor procurado com o elemento do meio (`baixo` e `alto` definem os limites). Se o chute for maior que o alvo, ajusta o limite superior (`meio - 1`); se for menor, ajusta o limite inferior (`meio + 1`), repetindo até encontrar o item ou esgotar o intervalo.
- **Quando utilizar:** Quando a coleção já está ordenada e você precisa fazer buscas rápidas.
- **Complexidade:** $O(\log n)$ no pior caso (tempo); $O(1)$ de espaço extra na versão iterativa.

## Exemplos

- **Busca em lista ordenada:** Em vez de checar item por item ($O(n)$), cortar o espaço de busca pela metade reduz drasticamente o número de comparações conforme o tamanho da entrada cresce.
- **Por que evitar se precisar ordenar antes:** Se a lista não estiver ordenada, ordenar primeiro e depois buscar perde parte da vantagem da busca rápida, já que a ordenação baseada em comparações custa $O(n \log n)$ no pior caso.

### Notação Big O


## Dúvidas

- https://gabrielschade.github.io/2019/06/16/algoritmos-i.html

**Revisar:**
- Controle de índices (`baixo`, `alto`, `meio`) e condição de parada do laço para evitar off-by-one ou overflow em `(baixo + alto) / 2`.
- Conexão com os arquivos práticos da pasta `cap1` (`PesquisaBinaria.java`, `Vetor.java`, `HashMapTest.java` e `exercicios/`).