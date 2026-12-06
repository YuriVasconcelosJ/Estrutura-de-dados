package cursoEstruturaDados;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class TestePeformanceLista {

    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<Integer>();
        List<Integer> linkedList = new LinkedList<Integer>();

        for (int i = 0; i < 1_000; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long inicioArray = System.currentTimeMillis();
        for (int i = 0; i < 1_000; i++) {
            arrayList.get(i);
        }
        long fimArrayList = System.currentTimeMillis();

        long inicioLinked = System.currentTimeMillis();
        for (int i = 0; i < 1_000; i++) {
            linkedList.get(i);
        }
        long fimLinked = System.currentTimeMillis();

        System.out.println("ArrayList tempo de acesso: " + (fimArrayList - inicioArray) + "ms");
        System.out.println("LinkedList tempo de acesso: " + (fimLinked - inicioLinked) +"ms");
    }

    // ArrayList tempo de acesso: 0ms
    // LinkedList tempo de acesso: 2ms
}
