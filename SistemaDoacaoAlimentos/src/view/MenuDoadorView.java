package view;

import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class MenuDoadorView extends JFrame {

    private Usuario usuarioLogado;

    public MenuDoadorView(Usuario usuario) {
        this.usuarioLogado = usuario;
        configurarTela();
    }

    private void configurarTela() {

        setTitle("Menu do Doador");
        setSize(400, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(5, 1, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel("Bem-vindo, " + usuarioLogado.getNome() + "!");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        painel.add(lblTitulo);

        JButton btnCadastrarAlimento = new JButton("Cadastrar Alimento");
        JButton btnListarAlimentos = new JButton("Listar Alimentos Disponíveis");
        JButton btnLogout = new JButton("Logout");

        painel.add(btnCadastrarAlimento);
        painel.add(btnListarAlimentos);
        painel.add(btnLogout);

        // Ações dos botões
        btnCadastrarAlimento.addActionListener(e -> {
            new TelaCadastrarAlimentosView(usuarioLogado).setVisible(true);
        });

        btnListarAlimentos.addActionListener(e -> {
            new TelaListarAlimentosView(usuarioLogado).setVisible(true);
        });

        btnLogout.addActionListener(e -> {
            dispose(); 
            new LoginView().setVisible(true);
        });

        add(painel);
    }
}
