# Capítulo 5 — Tabelas hash

## Conceitos aprendidos

### Tabelas hash (Hash Tables / Dicionários)

- **O que é:** Estrutura de dados que associa **chaves** a **valores** usando uma função de mapeamento para calcular diretamente onde o dado fica armazenado.
- **Como funciona:** Uma **função hash** transforma a chave em um índice dentro de um array interno. Ao buscar, inserir ou remover, o mesmo cálculo aponta direto para a posição correspondente, evitando varrer toda a estrutura.
- **Quando utilizar:** Quando você precisa de buscas, inserções ou remoções rápidas por chave (ex.: cache, contagem de frequência, mapeamento de IDs/registros, evitar consultas repetidas).
- **Complexidade:** **Caso médio:** $O(1)$ para busca, inserção e remoção; **Pior caso:** $O(n)$ quando ocorrem muitas colisões (ou todas as chaves caem no mesmo balde/posição).

### Colisões, função hash e fator de carga

- **Colisões:** Acontecem quando duas chaves diferentes geram o mesmo índice na tabela. Costumam ser tratadas com encadeamento (ex.: lista/bucket naquela posição) ou endereçamento aberto.
- **Função hash:** Precisa ser determinística (mesma chave sempre gera o mesmo resultado) e distribuir bem as chaves para evitar agrupamentos.
- **Fator de carga:** Relação entre a quantidade de itens armazenados e o tamanho da tabela. Quando fica alto, aumentam as colisões e o desempenho cai, exigindo redimensionamento (rehashing).

## Exemplos

- **Mapeamento chave-valor:** Em vez de procurar um item percorrendo uma lista inteira ($O(n)$), a tabela hash usa a chave para acessar o valor diretamente em tempo médio constante.
- **Prática em `cap5`:** `TabelaHashExemplo.java` demonstra o uso da estrutura na prática (e complementa testes de mapa que você já explorou no `cap1` com `HashMapTest.java`).

## Dúvidas

- Anote aqui links ou dúvidas específicas do capítulo.

**Revisar:**
- Como colisões são resolvidas e o impacto do fator de carga no redimensionamento da tabela.
- Diferença entre tempo médio $O(1)$ e pior caso $O(n)$ em tabelas hash.