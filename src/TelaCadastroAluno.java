
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class TelaCadastroAluno extends JFrame {

    private JTextField campoId;
    private JTextField campoNome;
    private JTextField campoIdade;
    private JTextField campoCurso;
    private JTextField campoPesquisa;

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TelaCadastroAluno() {

        setTitle("Cadastro de Aluno - CRUD");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel labelId = new JLabel("ID:");
        labelId.setBounds(30, 30, 100, 25);
        add(labelId);

        campoId = new JTextField();
        campoId.setBounds(100, 30, 80, 25);
        campoId.setEditable(false);
        add(campoId);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(30, 70, 100, 25);
        add(labelNome);

        campoNome = new JTextField();
        campoNome.setBounds(100, 70, 250, 25);
        add(campoNome);

        JLabel labelIdade = new JLabel("Idade:");
        labelIdade.setBounds(30, 110, 100, 25);
        add(labelIdade);

        campoIdade = new JTextField();
        campoIdade.setBounds(100, 110, 250, 25);
        add(campoIdade);

        JLabel labelCurso = new JLabel("Curso:");
        labelCurso.setBounds(30, 150, 100, 25);
        add(labelCurso);

        campoCurso = new JTextField();
        campoCurso.setBounds(100, 150, 250, 25);
        add(campoCurso);

        //ADD
        JLabel labelPesquisa = new JLabel("Pesquisar:");
        labelPesquisa.setBounds(30, 200, 80, 25);
        add(labelPesquisa);

        campoPesquisa = new JTextField();
        campoPesquisa.setBounds(110, 200, 240, 25);
        add(campoPesquisa);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(370, 200, 120, 25);
        add(btnBuscar);

        //
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(390, 30, 120, 35);
        add(btnSalvar);

        JButton btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBounds(390, 75, 120, 35);
        add(btnAtualizar);

        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.setBounds(390, 120, 120, 35);
        add(btnExcluir);

        JButton btnLimpar = new JButton("Limpar");
        btnLimpar.setBounds(390, 165, 120, 35);
        add(btnLimpar);

        //IMPLEMENTAÇÃO
        JButton btnOrdenarNome = new JButton("Ordenar Nome");
        btnOrdenarNome.setBounds(540, 30, 140, 35);
        add(btnOrdenarNome);

        JButton btnOrdenarIdade = new JButton("Ordenar Idade");
        btnOrdenarIdade.setBounds(540, 75, 140, 35);
        add(btnOrdenarIdade);
        //ok

        modeloTabela = new DefaultTableModel();

        modeloTabela.addColumn("ID");
        modeloTabela.addColumn("Nome");
        modeloTabela.addColumn("Idade");
        modeloTabela.addColumn("Curso");

        tabela = new JTable(modeloTabela);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(30, 240, 670, 230);
        add(scroll);

        carregarTabela();

        btnSalvar.addActionListener(e -> cadastrarAluno());

        btnAtualizar.addActionListener(e -> atualizarAluno());

        btnExcluir.addActionListener(e -> excluirAluno());

        btnLimpar.addActionListener(e -> limparCampos());

        //implementações
        btnOrdenarNome.addActionListener(e -> carregarTabelaPorNome());

        btnOrdenarIdade.addActionListener(e -> carregarTabelaPorIdade());

        btnBuscar.addActionListener(e -> pesquisarAluno());

        //
        tabela.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                preencherCampos();
            }
        });
    }

    private void cadastrarAluno() {

        String nome = campoNome.getText();
        String idadeTexto = campoIdade.getText();
        String curso = campoCurso.getText();

        // Nome vazio
        if (nome.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "O nome não pode ficar vazio!");
            return;
        }

        // Nome só letras
        if (!nome.matches("[A-Za-zÀ-ÿ ]+")) {
            JOptionPane.showMessageDialog(null, "O nome deve conter apenas letras!");
            return;
        }

        // Idade vazia
        if (idadeTexto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "A idade não pode ficar vazia!");
            return;
        }

        // Curso vazio
        if (curso.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "O curso não pode ficar vazio!");
            return;
        }

        try {
            int idade = Integer.parseInt(idadeTexto);

            // Idade negativa
            if (idade < 0) {
                JOptionPane.showMessageDialog(null, "A idade não pode ser negativa!");
                return;
            }

            // Idade maior que 120
            if (idade > 120) {
                JOptionPane.showMessageDialog(null, "A idade deve estar entre 0 e 120 anos!");
                return;
            }

            Aluno aluno = new Aluno(nome.trim(), idade, curso.trim());

            AlunoDAO dao = new AlunoDAO();
            dao.inserir(aluno);

            JOptionPane.showMessageDialog(null, "Aluno cadastrado com sucesso!");

            limparCampos();
            carregarTabela();

        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(null, "Idade deve ser numérica!");
        }
    }

    private void atualizarAluno() {

        if (campoId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Selecione um aluno na tabela!");
            return;
        }

        String nome = campoNome.getText();
        String idadeTexto = campoIdade.getText();
        String curso = campoCurso.getText();

        if (nome.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "O nome não pode ficar vazio!");
            return;
        }

        if (!nome.matches("[A-Za-zÀ-ÿ ]+")) {
            JOptionPane.showMessageDialog(null, "O nome deve conter apenas letras!");
            return;
        }

        if (idadeTexto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "A idade não pode ficar vazia!");
            return;
        }

        if (curso.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "O curso não pode ficar vazio!");
            return;
        }

        try {
            int id = Integer.parseInt(campoId.getText());
            int idade = Integer.parseInt(idadeTexto);

            if (idade < 0) {
                JOptionPane.showMessageDialog(null, "A idade não pode ser negativa!");
                return;
            }

            if (idade > 120) {
                JOptionPane.showMessageDialog(null, "A idade deve estar entre 0 e 120 anos!");
                return;
            }

            Aluno aluno = new Aluno(id, nome, idade, curso);

            AlunoDAO dao = new AlunoDAO();
            dao.atualizar(aluno);

            JOptionPane.showMessageDialog(null, "Aluno atualizado com sucesso!");

            limparCampos();
            carregarTabela();

        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(null, "Idade deve ser numérica!");
        }
    }

    private void excluirAluno() {

        if (campoId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Selecione um aluno na tabela!");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                null,
                "Deseja realmente excluir este aluno?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta == JOptionPane.YES_OPTION) {

            int id = Integer.parseInt(campoId.getText());

            AlunoDAO dao = new AlunoDAO();
            dao.excluir(id);

            JOptionPane.showMessageDialog(null, "Aluno excluído com sucesso!");

            limparCampos();
            carregarTabela();
        }
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        AlunoDAO dao = new AlunoDAO();
        ArrayList<Aluno> lista = dao.selecionarTodos();
        for (Aluno aluno : lista) {
            modeloTabela.addRow(new Object[]{
                aluno.getId(),
                aluno.getNome(),
                aluno.getIdade(),
                aluno.getCurso()
            });
        }
    }

    private void preencherCampos() {
        int linha = tabela.getSelectedRow();
        if (linha != -1) {
            campoId.setText(modeloTabela.getValueAt(linha,
                    0).toString());
            campoNome.setText(modeloTabela.getValueAt(linha,
                    1).toString());
            campoIdade.setText(modeloTabela.getValueAt(linha,
                    2).toString());
            campoCurso.setText(modeloTabela.getValueAt(linha,
                    3).toString());
        }
    }

    private void limparCampos() {
        campoId.setText("");
        campoNome.setText("");
        campoIdade.setText("");
        campoCurso.setText("");
        tabela.clearSelection();
    }

    private void carregarTabelaPorNome() {

        modeloTabela.setRowCount(0);

        AlunoDAO dao = new AlunoDAO();

        ArrayList<Aluno> lista
                = dao.selecionarOrdenadoPorNome();

        for (Aluno aluno : lista) {

            modeloTabela.addRow(new Object[]{
                aluno.getId(),
                aluno.getNome(),
                aluno.getIdade(),
                aluno.getCurso()
            });
        }
    }

    private void carregarTabelaPorIdade() {

        modeloTabela.setRowCount(0);

        AlunoDAO dao = new AlunoDAO();

        ArrayList<Aluno> lista
                = dao.selecionarOrdenadoPorIdade();

        for (Aluno aluno : lista) {

            modeloTabela.addRow(new Object[]{
                aluno.getId(),
                aluno.getNome(),
                aluno.getIdade(),
                aluno.getCurso()
            });
        }
    }

    private void pesquisarAluno() {

        String nomePesquisa = campoPesquisa.getText();

        if (nomePesquisa.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Digite um nome para pesquisar!"
            );

            return;
        }

        modeloTabela.setRowCount(0);

        AlunoDAO dao = new AlunoDAO();

        ArrayList<Aluno> lista
                = dao.pesquisarPorNome(nomePesquisa);

        if (lista.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Nenhum aluno encontrado!"
            );

            return;
        }

        for (Aluno aluno : lista) {

            modeloTabela.addRow(new Object[]{
                aluno.getId(),
                aluno.getNome(),
                aluno.getIdade(),
                aluno.getCurso()
            });
        }
    }

}
