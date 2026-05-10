import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

// classe responsavel por salvar e carregar as tarefas em um arquivo texto
// separei essa parte pra nao misturar com o codigo da tela
public class ArquivoTarefas {

    // nome do arquivo onde vou guardar as tarefas
    private static final String NOME_ARQUIVO = "tarefas.txt";

    // salva todas as tarefas no arquivo
    // formato de cada linha: 0|descricao  ou  1|descricao
    // o numero indica se a tarefa esta concluida (1) ou nao (0)
    public static void salvar(List<Tarefa> tarefas) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(NOME_ARQUIVO))) {
            for (Tarefa t : tarefas) {
                int marcador = t.isConcluida() ? 1 : 0;
                writer.println(marcador + "|" + t.getDescricao());
            }
        } catch (IOException e) {
            // se nao conseguir salvar, so aviso no console
            // (decidi nao travar o programa por causa disso)
            System.out.println("Nao consegui salvar as tarefas: " + e.getMessage());
        }
    }

    // le o arquivo e devolve a lista de tarefas
    // se o arquivo ainda nao existe, devolvo uma lista vazia
    public static List<Tarefa> carregar() {
        List<Tarefa> tarefas = new ArrayList<>();
        File arquivo = new File(NOME_ARQUIVO);

        // primeira vez que o programa roda, o arquivo ainda nao existe
        if (!arquivo.exists()) {
            return tarefas;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                // tento separar a linha pelo "|"
                int posSeparador = linha.indexOf("|");
                if (posSeparador > 0) {
                    String marcador = linha.substring(0, posSeparador);
                    String descricao = linha.substring(posSeparador + 1);
                    boolean concluida = marcador.equals("1");
                    tarefas.add(new Tarefa(descricao, concluida));
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }

        return tarefas;
    }
}
