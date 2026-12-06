package entendendoAlgoritmos.cap5;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TabelaHashExemplo {

    private static class Entrada<K, V> {
        final K chave;
        V valor;

        Entrada(K chave, V valor) {
            this.chave = chave;
            this.valor = valor;
        }

    }

    public static class TabelaHash<K, V> {
        private int capacidade;
        private final double LIMITEFATORCARGA;
        private int tamanho;
        private List<List<Entrada<K, V>>> baldes;
        private int totalRedimensionamento;

        public TabelaHash(int capacidadeInicial, double limiteFatorCarga) {
            this.capacidade = capacidadeInicial;
            this.LIMITEFATORCARGA = limiteFatorCarga;
            this.tamanho = 0;
            this.totalRedimensionamento = 0;
            this.baldes = criarBaldes(this.capacidade);

        }

        private List<List<Entrada<K, V>>> criarBaldes(int quantidades) {
            List<List<Entrada<K, V>>> lista = new ArrayList<>(quantidades);
            for (int i = 0; i < quantidades; i++) {
                lista.add(new ArrayList<>());
            }
            return lista;
        }

        private int indice(K chave, int cap) {
            return Math.floorMod(Objects.hashCode(chave), cap);
        }

        public double fatorDeCarga() {
            return (double) tamanho / capacidade;
        }

    }

}
