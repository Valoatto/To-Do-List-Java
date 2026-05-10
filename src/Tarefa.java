// classe que representa uma tarefa
// cada tarefa tem uma descricao e um status (concluida ou nao)
public class Tarefa {

    private String descricao;
    private boolean concluida;

    // construtor que uso quando o usuario cria uma nova tarefa
    // toda tarefa nova comeca como nao concluida
    public Tarefa(String descricao) {
        this.descricao = descricao;
        this.concluida = false;
    }

    // construtor que uso quando carrego do arquivo
    // ai eu ja sei se a tarefa estava concluida ou nao
    public Tarefa(String descricao, boolean concluida) {
        this.descricao = descricao;
        this.concluida = concluida;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    // sobrescrevo o toString pra a tarefa aparecer formatada na lista
    // [X] quando concluida e [ ] quando ainda esta pendente
    @Override
    public String toString() {
        if (concluida) {
            return "[X]  " + descricao;
        }
        return "[  ]  " + descricao;
    }
}
