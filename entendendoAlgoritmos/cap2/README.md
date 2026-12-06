# Capítulo 2 — Ordenação por seleção

## Conceitos aprendidos

### Arrays

- **O que é:** Estrutura de dados que armazena elementos em posições contíguas na memória.
- **Como funciona:** No momento da criação, reserva um bloco contínuo de memória para um tamanho definido. Como os endereços são sequenciais e previsíveis, o cálculo do endereço de qualquer índice é direto.
- **Quando utilizar:** Quando você precisa de acesso direto e rápido por índice ($O(1)$) e conhece ou consegue estimar bem a capacidade necessária.
- **Complexidade:** Acesso por índice $O(1)$; inserção/remoção no meio ou início costumam exigir deslocamento de elementos ($O(n)$); redimensionamento quando lota custa $O(n)$ na cópia.

### Listas encadeadas

- **O que é:** Estrutura linear formada por nós onde cada elemento aponta para o próximo (e, nas duplamente encadeadas, também para o anterior), sem exigir posições contíguas na memória.
- **Como funciona:** Os nós ficam espalhados na memória e se ligam por referências/ponteiros. Para acessar a $k$-ésima posição, é preciso percorrer nó a nó a partir do início.
- **Quando utilizar:** Quando há muitas inserções ou remoções frequentes (especialmente no início ou quando já se tem a referência do nó) e o tamanho varia bastante sem necessidade de acesso aleatório por índice.
- **Complexidade:** Acesso por índice $O(n)$; inserção/remoção no início (ou com referência direta ao nó) $O(1)$ (busca até o ponto ainda pode ser $O(n)$).

### Ordenação por seleção (Selection Sort)

- **O que é:** Algoritmo de ordenação que encontra repetidamente o menor (ou maior) elemento da parte não ordenada e o coloca na posição correta.
- **Como funciona:** Divide a lista mentalmente entre parte ordenada e parte não ordenada. A cada passada, varre os elementos restantes para achar o menor valor e o move para a próxima posição da parte ordenada.
- **Quando utilizar:** Em conjuntos pequenos, fins didáticos ou cenários simples onde o custo quadrático não é um gargalo.
- **Complexidade:** $O(n^2)$ no tempo (laço externo percorrendo $n$ posições e busca do menor percorrendo até $n$ elementos); $O(1)$ de espaço extra in-place.

## Exemplos

- **Array vs. lista encadeada na memória:** No array, a alocação contígua permite ir direto ao índice `i` em $O(1)$, mas passar do limite exige alocar um novo bloco e copiar os elementos (redimensionamento). Na lista encadeada, não há redimensionamento por bloco contíguo, mas achar um item pelo índice exige caminhar pelos ponteiros.
- **Ordenação por seleção na prática:** Em `BuscaMenor.java` e `Ordenacao.java`, a lógica gira em torno de localizar o menor elemento e montar a sequência ordenada passo a passo.


## Dúvidas
