package cap1;

public class Vetor {

    private String[] elementos;
    private int tamanho;

    public Vetor(final int capacidade) {
        this.elementos = new String[capacidade];
        this.tamanho = 0;
    }

    public boolean add(final String elemento)  {
        aumentaCapacidade(); 
        if (tamanho < elementos.length) {
            elementos[tamanho] = elemento;
            tamanho++;
            return true;
        } else {
            return false;
        }

    }

    private void aumentaCapacidade() {
        if (tamanho == elementos.length) {
            String[] elementosNovos = new String[elementos.length * 2];
            for (int i = 0; i < elementos.length; i++) {
                elementosNovos[i] = elementos[i];
            }
            elementos = elementosNovos;
        }
    }

    /**
     * Implementação ruim, pois temos q percorrer todo o array para add o elemento em sua posição
     */
    // public void add(final String element) {
    // for (int i = 0; i < elementos.length; i++) {
    // if (elementos[i] == null) {
    // this.elementos[i] = element;
    // break;

    // }
    // }
    // }

}
