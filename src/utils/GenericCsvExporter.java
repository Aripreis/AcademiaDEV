package utils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class GenericCsvExporter {

    private GenericCsvExporter() {}

    public static <T> String exportar(List<T> lista, String[] colunasSelecionadas) {
        if (lista == null || lista.isEmpty()) {
            return "Nenhum dado para exportar.";
        }

        StringBuilder csv = new StringBuilder();

        // Cabeçalho
        csv.append(String.join(",", colunasSelecionadas)).append("\n");

        // Dados
        for (T objeto : lista) {
            List<String> valores = new ArrayList<>();
            for (String coluna : colunasSelecionadas) {
                try {
                    Field field = encontrarCampo(objeto.getClass(), coluna);
                    field.setAccessible(true);
                    Object valor = field.get(objeto);
                    String valorStr = (valor != null) ? valor.toString() : "";
                    // Escapar vírgulas e aspas
                    if (valorStr.contains(",") || valorStr.contains("\"")) {
                        valorStr = "\"" + valorStr.replace("\"", "\"\"") + "\"";
                    }
                    valores.add(valorStr);
                } catch (NoSuchFieldException | IllegalAccessException e) {
                    valores.add("N/A");
                }
            }
            csv.append(String.join(",", valores)).append("\n");
        }

        return csv.toString();
    }

    /**
     * Busca um campo na classe ou em suas superclasses.
     */
    private static Field encontrarCampo(Class<?> clazz, String nome) throws NoSuchFieldException {
        Class<?> atual = clazz;
        while (atual != null) {
            try {
                return atual.getDeclaredField(nome);
            } catch (NoSuchFieldException e) {
                atual = atual.getSuperclass();
            }
        }
        throw new NoSuchFieldException("Campo '" + nome + "' não encontrado.");
    }

    /**
     * Lista todos os campos disponíveis de uma classe (incluindo superclasses).
     */
    public static List<String> listarCamposDisponiveis(Class<?> clazz) {
        List<String> campos = new ArrayList<>();
        Class<?> atual = clazz;
        while (atual != null && atual != Object.class) {
            for (Field field : atual.getDeclaredFields()) {
                campos.add(field.getName());
            }
            atual = atual.getSuperclass();
        }
        return campos;
    }

    /**
     * Interface interativa para selecionar colunas e exportar.
     */
    public static <T> void exportarInterativo(Scanner leitor, List<T> lista, String tipoNome) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("Nenhum dado disponível para exportar.");
            return;
        }

        Class<?> clazz = lista.get(0).getClass();
        List<String> camposDisponiveis = listarCamposDisponiveis(clazz);

        System.out.println("\n--- Exportação CSV: " + tipoNome + " ---");
        System.out.println("Campos disponíveis:");
        for (int i = 0; i < camposDisponiveis.size(); i++) {
            System.out.printf("  %d. %s\n", i + 1, camposDisponiveis.get(i));
        }

        System.out.print("Digite os números dos campos desejados (separados por vírgula): ");
        String entrada = leitor.nextLine();

        String[] indices = entrada.split(",");
        List<String> colunasSelecionadas = new ArrayList<>();
        for (String idx : indices) {
            try {
                int i = Integer.parseInt(idx.trim()) - 1;
                if (i >= 0 && i < camposDisponiveis.size()) {
                    colunasSelecionadas.add(camposDisponiveis.get(i));
                }
            } catch (NumberFormatException e) {
                // Ignorar entradas inválidas
            }
        }

        if (colunasSelecionadas.isEmpty()) {
            System.out.println("Nenhuma coluna válida selecionada.");
            return;
        }

        String csv = exportar(lista, colunasSelecionadas.toArray(new String[0]));
        System.out.println("\n--- CSV Gerado ---");
        System.out.println(csv);
    }
}
