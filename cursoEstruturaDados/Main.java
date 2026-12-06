package cursoEstruturaDados;

public class Main {

    public static void main(String[] args) {
        Vetor nomes = new Vetor(5);

        try {
            nomes.add("Hillary");
            nomes.add("Ranny");
            nomes.add("Aquino");
            nomes.add("Yuri");
            nomes.add("Sabino");
            nomes.add("Amanda");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}
