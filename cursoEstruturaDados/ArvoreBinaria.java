package cursoEstruturaDados;

public class ArvoreBinaria {

    private Folha folha;
    private ArvoreBinaria arvoreBinariaEsquerda;
    private ArvoreBinaria arvoreBinariaDireita;

    public ArvoreBinaria() {
        this.folha = null;
        this.arvoreBinariaEsquerda = null;
        this.arvoreBinariaDireita = null;
    }

    public ArvoreBinaria(Folha folha) {
        this.folha = folha;
        this.arvoreBinariaDireita = null;
        this.arvoreBinariaEsquerda= null;
    }

    public boolean isEmpty() {
        return this.folha == null;
    }

    public void inserir(Folha novo) {
        if(isEmpty()) {
            
        }
    }
}
