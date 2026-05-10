import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JLabel;
import javax.swing.JList;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

// classe que customiza como cada tarefa aparece na JList
// uso ela pra mudar a cor da tarefa quando esta concluida
public class RendererTarefa extends DefaultListCellRenderer {

    private final Color CORTEXTONORMAL = new Color(50, 50, 50);
    private final Color CORTEXTOCONCLUIDA = new Color(160, 160, 160);

    @Override
    public Component getListCellRendererComponent(JList<?> lista, Object valor,
            int indice, boolean selecionada, boolean focada) {

        // chamo o metodo padrao primeiro pra herdar o comportamento normal
        // (selecao, foco, etc)
        JLabel label = (JLabel) super.getListCellRendererComponent(
            lista, valor, indice, selecionada, focada);

        // mudo a cor do texto se a tarefa estiver concluida
        if (valor instanceof Tarefa) {
            Tarefa t = (Tarefa) valor;
            if (t.isConcluida()) {
                label.setForeground(CORTEXTOCONCLUIDA);
            } else {
                label.setForeground(CORTEXTONORMAL);
            }
        }

        // dou um espacinho na esquerda pra ficar mais bonito
        label.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        label.setFont(new Font("SansSerif", Font.PLAIN, 14));

        return label;
    }
}
