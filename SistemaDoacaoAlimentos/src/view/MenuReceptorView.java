package view;

import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class MenuReceptorView extends JFrame {

    private Usuario usuarioLogado;

    public MenuReceptorView(Usuario usuario) {
        this.usuarioLogado = usuario;
        configurarTela();
    }

    private void configurarTela() {

        setTitle("Menu do Receptor");
        setSize(400, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(5, 1, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel("Bem-vindo, " + usuarioLogado.getNome() + "!");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        painel.add(lblTitulo);

        JButton btnListarAlimentos = new JButton("Ver Alimentos Disponíveis");
        JButton btnSolicitar = new JButton("Solicitar Doação (visual)");
        JButton btnLogout = new JButton("Logout");

        painel.add(btnListarAlimentos);
        painel.add(btnSolicitar);
        painel.add(btnLogout);

        // Ações
        btnListarAlimentos.addActionListener(e -> {
            new TelaListarAlimentosView(usuarioLogado).setVisible(true);
        });

        btnSolicitar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Funcionalidade visual apenas.\n" +
                "No projeto real, o receptor poderia solicitar doações.");
        });

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginView().setVisible(true);
        });

        add(painel);
    }
}
