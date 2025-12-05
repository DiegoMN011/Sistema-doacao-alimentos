package view;

import data.BancoSimulado;
import model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MenuAdminView extends JFrame {

    private Usuario usuarioLogado;

    public MenuAdminView(Usuario usuario) {
        this.usuarioLogado = usuario;
        configurarTela();
    }

    private void configurarTela() {

        setTitle("Menu do Administrador");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel("Bem-vindo, administrador " + usuarioLogado.getNome());
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));

        painel.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel(new GridLayout(3, 1, 10, 10));

        JButton btnListarUsuarios = new JButton("Listar Usuários Cadastrados");
        JButton btnListarAlimentos = new JButton("Listar Alimentos Disponíveis");
        JButton btnLogout = new JButton("Logout");

        painelBotoes.add(btnListarUsuarios);
        painelBotoes.add(btnListarAlimentos);
        painelBotoes.add(btnLogout);

        painel.add(painelBotoes, BorderLayout.CENTER);

        add(painel);

        btnListarUsuarios.addActionListener(e -> listarUsuarios());

        btnListarAlimentos.addActionListener(e ->
                new TelaListarAlimentosView(usuarioLogado).setVisible(true));

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginView().setVisible(true);
        });
    }

    private void listarUsuarios() {

        JFrame janelaUsuarios = new JFrame("Usuários Cadastrados");
        janelaUsuarios.setSize(500, 300);
        janelaUsuarios.setLocationRelativeTo(null);

        String[] colunas = {"Nome", "Email", "Tipo"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0);

        JTable tabela = new JTable(modelo);

        for (Usuario u : BancoSimulado.usuarios) {
            modelo.addRow(new Object[]{
                    u.getNome(),
                    u.getEmail(),
                    u.getTipo()
            });
        }

        janelaUsuarios.add(new JScrollPane(tabela));
        janelaUsuarios.setVisible(true);
    }
}
