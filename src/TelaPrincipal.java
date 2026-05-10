import javax.swing.*;
import java.awt.*;
import java.util.List;

// classe que monta a janela principal e cuida das acoes do usuario
public class TelaPrincipal extends JFrame {

    // lista que guarda todas as tarefas em memoria
    private List<Tarefa> tarefas;

    // componentes da tela que preciso acessar de varios metodos
    private JTextField campoNovaTarefa;
    private DefaultListModel<Tarefa> modeloLista;
    private JList<Tarefa> listaVisual;
    private JLabel labelContador;
    private JComboBox<String> comboFiltro;

    // paleta de cores escolhida pra deixar a interface clean
    private final Color CORFUNDO = new Color(245, 245, 245);
    private final Color CORBRANCA = Color.WHITE;
    private final Color CORAZUL = new Color(74, 144, 226);
    private final Color CORVERDE = new Color(76, 175, 80);
    private final Color CORVERMELHA = new Color(220, 100, 100);
    private final Color CORTEXTO = new Color(50, 50, 50);
    private final Color CORBORDA = new Color(220, 220, 220);
    private final Color CORSELECAO = new Color(220, 235, 250);

    public TelaPrincipal() {
        // ja carrego as tarefas que estavam salvas do uso anterior
        tarefas = ArquivoTarefas.carregar();

        configurarJanela();
        montarTopo();
        montarLista();
        montarRodape();

        // atualizo a tela pra mostrar o que foi carregado
        atualizarLista();
    }

    // configuracoes basicas da janela
    private void configurarJanela() {
        setTitle("Lista de Tarefas");
        setSize(520, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centraliza na tela
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(CORFUNDO);
    }

    // monta a parte de cima: campo de texto + botao adicionar
    private void montarTopo() {
        JPanel topo = new JPanel(new BorderLayout(8, 0));
        topo.setBackground(CORFUNDO);
        topo.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        campoNovaTarefa = new JTextField();
        campoNovaTarefa.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campoNovaTarefa.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(CORBORDA, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        // permito adicionar a tarefa apertando Enter no campo
        campoNovaTarefa.addActionListener(e -> adicionarTarefa());

        JButton botaoAdicionar = criarBotao("Adicionar", CORAZUL, Color.WHITE);
        botaoAdicionar.addActionListener(e -> adicionarTarefa());

        topo.add(campoNovaTarefa, BorderLayout.CENTER);
        topo.add(botaoAdicionar, BorderLayout.EAST);

        add(topo, BorderLayout.NORTH);
    }

    // monta a lista de tarefas no centro da tela
    private void montarLista() {
        // o DefaultListModel eh o que controla os itens da JList
        // sempre que adiciono ou removo dele, a lista visual atualiza
        modeloLista = new DefaultListModel<>();

        listaVisual = new JList<>(modeloLista);
        listaVisual.setBackground(CORBRANCA);
        listaVisual.setSelectionBackground(CORSELECAO);
        listaVisual.setSelectionForeground(CORTEXTO);
        listaVisual.setFixedCellHeight(36);
        listaVisual.setCellRenderer(new RendererTarefa());

        // coloco a lista dentro de um JScrollPane pra ter rolagem
        // se tiver muitas tarefas
        JScrollPane scroll = new JScrollPane(listaVisual);
        scroll.setBorder(BorderFactory.createLineBorder(CORBORDA, 1));

        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(CORFUNDO);
        painel.setBorder(BorderFactory.createEmptyBorder(0, 15, 5, 15));
        painel.add(scroll, BorderLayout.CENTER);

        add(painel, BorderLayout.CENTER);
    }

    // monta o rodape com botoes, filtro e contador
    private void montarRodape() {
        JPanel rodape = new JPanel(new BorderLayout(8, 0));
        rodape.setBackground(CORFUNDO);
        rodape.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        // botoes da esquerda
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        botoes.setBackground(CORFUNDO);

        JButton botaoConcluir = criarBotao("Concluir", CORVERDE, Color.WHITE);
        botaoConcluir.addActionListener(e -> alternarConcluida());

        JButton botaoRemover = criarBotao("Remover", CORVERMELHA, Color.WHITE);
        botaoRemover.addActionListener(e -> removerTarefa());

        botoes.add(botaoConcluir);
        botoes.add(botaoRemover);

        // filtro e contador da direita
        JPanel direita = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        direita.setBackground(CORFUNDO);

        comboFiltro = new JComboBox<>(new String[]{"Todas", "Pendentes", "Concluidas"});
        comboFiltro.setFont(new Font("SansSerif", Font.PLAIN, 13));
        comboFiltro.setBackground(Color.WHITE);
        // toda vez que o filtro muda, eu atualizo a lista
        comboFiltro.addActionListener(e -> atualizarLista());

        labelContador = new JLabel();
        labelContador.setFont(new Font("SansSerif", Font.PLAIN, 13));
        labelContador.setForeground(CORTEXTO);

        direita.add(comboFiltro);
        direita.add(labelContador);

        rodape.add(botoes, BorderLayout.WEST);
        rodape.add(direita, BorderLayout.EAST);

        add(rodape, BorderLayout.SOUTH);
    }

    // metodo auxiliar pra criar botoes ja com o estilo certo
    // assim nao preciso repetir essas linhas em cada botao
    private JButton criarBotao(String texto, Color cor, Color corTexto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("SansSerif", Font.PLAIN, 13));
        botao.setBackground(cor);
        botao.setForeground(corTexto);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(true);
        botao.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        return botao;
    }

    // adiciona uma nova tarefa na lista
    private void adicionarTarefa() {
        // pego o texto e tiro espacos do comeco e do fim
        String texto = campoNovaTarefa.getText().trim();

        // verifico se o campo nao esta vazio
        // se estiver, nao faco nada
        if (texto.isEmpty()) {
            return;
        }

        tarefas.add(new Tarefa(texto));
        campoNovaTarefa.setText(""); // limpo o campo pra proxima tarefa

        ArquivoTarefas.salvar(tarefas);
        atualizarLista();
    }

    // marca a tarefa selecionada como concluida
    // se ja estiver concluida, desmarca (deixei dos dois jeitos)
    private void alternarConcluida() {
        Tarefa selecionada = listaVisual.getSelectedValue();

        // se nada esta selecionado, aviso o usuario
        if (selecionada == null) {
            mostrarAviso("Selecione uma tarefa antes.");
            return;
        }

        selecionada.setConcluida(!selecionada.isConcluida());

        ArquivoTarefas.salvar(tarefas);
        atualizarLista();
    }

    // remove a tarefa que esta selecionada
    private void removerTarefa() {
        Tarefa selecionada = listaVisual.getSelectedValue();

        if (selecionada == null) {
            mostrarAviso("Selecione uma tarefa antes.");
            return;
        }

        tarefas.remove(selecionada);

        ArquivoTarefas.salvar(tarefas);
        atualizarLista();
    }

    // atualiza a lista visual considerando o filtro escolhido
    // tambem atualiza o contador que aparece no rodape
    private void atualizarLista() {
        modeloLista.clear();
        String filtro = (String) comboFiltro.getSelectedItem();

        // percorro todas as tarefas e adiciono so as que combinam com o filtro
        for (Tarefa t : tarefas) {
            if (filtro.equals("Todas")) {
                modeloLista.addElement(t);
            } else if (filtro.equals("Pendentes") && !t.isConcluida()) {
                modeloLista.addElement(t);
            } else if (filtro.equals("Concluidas") && t.isConcluida()) {
                modeloLista.addElement(t);
            }
        }

        // conto quantas tarefas estao concluidas pra mostrar no contador
        int concluidas = 0;
        for (Tarefa t : tarefas) {
            if (t.isConcluida()) {
                concluidas++;
            }
        }

        labelContador.setText("Total: " + tarefas.size() + "   Concluidas: " + concluidas);
    }

    // mostra um aviso simples na tela pro usuario
    private void mostrarAviso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Aviso",
            JOptionPane.INFORMATION_MESSAGE);
    }
}
