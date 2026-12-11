import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class CadastroPorSexo {

    public static void main(String[] args) {
        // Cada grupo é uma lista; o Map liga o nome do grupo à sua lista.
        // O LinkedHashMap mantém a ordem em que os grupos foram criados: masculino primeiro, depois feminino.
        Map<String, List<String>> grupos = new LinkedHashMap<>();
        grupos.put("Masculino", new ArrayList<>());
        grupos.put("Feminino", new ArrayList<>());

        try (Scanner entrada = new Scanner(System.in)) {
            System.out.println("Cadastro de pessoas. Deixe o nome em branco para encerrar.");

            while (true) {
                System.out.print("Nome: ");
                String nome = entrada.nextLine().trim();
                if (nome.isEmpty()) {
                    break;
                }

                String grupo = lerGrupo(entrada);
                grupos.get(grupo).add(nome);
            }
        }

        System.out.println();
        for (Map.Entry<String, List<String>> grupo : grupos.entrySet()) {
            System.out.println("Grupo " + grupo.getKey().toLowerCase() + ": " + grupo.getValue());
        }
    }

    // Repete a pergunta até reconhecer o sexo. Aceita a letra ou a palavra, em maiúsculas ou minúsculas.
    static String lerGrupo(Scanner entrada) {
        while (true) {
            System.out.print("Sexo (M/F): ");
            String sexo = entrada.nextLine().trim().toUpperCase();

            switch (sexo) {
                case "M", "MASCULINO" -> {
                    return "Masculino";
                }
                case "F", "FEMININO" -> {
                    return "Feminino";
                }
                default -> System.out.println("Sexo não reconhecido. Digite M para masculino ou F para feminino.");
            }
        }
    }
}
