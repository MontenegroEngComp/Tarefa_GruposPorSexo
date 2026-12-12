import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CadastroPorSexo {

    public static void main(String[] args) {
        // Cada grupo é uma lista; o Map liga o nome do grupo à sua lista.
        // O LinkedHashMap mantém a ordem em que os grupos foram criados: masculino primeiro, depois feminino.
        Map<String, List<String>> grupos = new LinkedHashMap<>();
        grupos.put("Masculino", new ArrayList<>());
        grupos.put("Feminino", new ArrayList<>());

        try (Scanner entrada = new Scanner(System.in, codificacaoDaEntrada())) {
            System.out.println("Cadastro de pessoas. Deixe o nome em branco para encerrar.");

            while (true) {
                System.out.print("Nome: ");
                if (!entrada.hasNextLine()) {
                    System.out.println();
                    break;
                }
                // Remove o BOM que o PowerShell acrescenta ao início da entrada redirecionada.
                String nome = entrada.nextLine().replace("\uFEFF", "").trim();
                if (nome.isEmpty()) {
                    break;
                }

                String grupo = lerGrupo(entrada);
                grupos.get(grupo).add(nome);
            }
        } catch (NoSuchElementException e) {
            // A entrada terminou depois de um nome e antes do sexo: essa pessoa fica de fora.
            System.out.println();
            System.out.println("A entrada foi encerrada antes do sexo da última pessoa. Ela não foi cadastrada.");
        }

        System.out.println();
        for (Map.Entry<String, List<String>> grupo : grupos.entrySet()) {
            imprimirGrupo(grupo.getKey(), grupo.getValue());
        }
    }

    // Repete a pergunta até reconhecer o sexo. Aceita a letra ou a palavra, em maiúsculas ou minúsculas.
    static String lerGrupo(Scanner entrada) {
        while (true) {
            System.out.print("Sexo (M/F): ");
            String sexo = entrada.nextLine().trim().toUpperCase();

            switch (sexo) {
                case "M":
                case "MASCULINO":
                    return "Masculino";
                case "F":
                case "FEMININO":
                    return "Feminino";
                default:
                    System.out.println("Sexo não reconhecido. Digite M para masculino ou F para feminino.");
            }
        }
    }

    static void imprimirGrupo(String nomeDoGrupo, List<String> pessoas) {
        System.out.println("Grupo " + nomeDoGrupo.toLowerCase() + " (" + pessoas.size() + "):");
        if (pessoas.isEmpty()) {
            System.out.println("  nenhuma pessoa");
        }
        for (String pessoa : pessoas) {
            System.out.println("  " + pessoa);
        }
    }

    // No terminal, lê com a codificação do console (no Windows, em geral, a página de código 850).
    // Sem isso, nomes com acento, como "João", chegariam corrompidos. Com a entrada redirecionada, usa UTF-8.
    static Charset codificacaoDaEntrada() {
        if (System.console() == null) {
            return StandardCharsets.UTF_8;
        }

        // O Java informa a codificação do console em stdout.encoding. Antes da versão 19, era sun.stdout.encoding.
        String codificacao = System.getProperty("stdout.encoding", System.getProperty("sun.stdout.encoding"));
        return codificacao != null ? Charset.forName(codificacao) : Charset.defaultCharset();
    }
}
