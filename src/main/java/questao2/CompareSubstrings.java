package questao2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CompareSubstrings {

    public String getSmallestAndLargest(String s, int k) {

        if (s == null || k <= 0 || k > s.length()) {
            throw new IllegalArgumentException("Erro: Palavra inválida ou tamanho 'k' incorreto.");
        }

        List<String> pedacos = new ArrayList<>();

        for (int i = 0; i <= s.length() - k; i++) {
            pedacos.add(s.substring(i, i + k));
        }

        Collections.sort(pedacos);

        String menor = pedacos.get(0);

        String maior = pedacos.get(pedacos.size() - 1);

        return menor + "\n" + maior;
    }
}