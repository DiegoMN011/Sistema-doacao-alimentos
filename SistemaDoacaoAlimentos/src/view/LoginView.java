package view;

import data.BancoSimulado;
import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtSenha;

    public LoginView() {
        configurarTela();
    }

    private void configurarTela() {

        setTitle("Login - Sistema de Doação de Alimentos");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(4, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        painel.add(new JLabel("E-mail:"));
        txtEmail = new JTextField();
        painel.add(txtEmail);

        painel.add(new JLabel("Senha:"));
        txtSenha = new JPasswordField();
        painel.add(txtSenha);

        JButton btnLogin = new JButton("Entrar");
        JButton btnCadastrar = new JButton("Cadastrar");

        painel.add(btnLogin);
        painel.add(btnCadastrar);

        // Ações
        btnLogin.addActionListener(e -> fazerLogin());
        btnCadastrar.addActionListener(e -> new CadastroView().setVisible(true));

        add(painel);
    }

    private void fazerLogin() {

        String email = txtEmail.getText().trim();
        String senha = new String(txtSenha.getPassword());

        Usuario usuarioLogado = null;

        // Procura usuário cadastrado no banco simulado
        for (Usuario u : BancoSimulado.usuarios) {
            if (u.getEmail().equals(email) && u.getSenha().equals(senha)) {
                usuarioLogado = u;
                break;
            }
        }

        if (usuarioLogado == null) {
            JOptionPane.showMessageDialog(this, "Login inválido!");
            return;
        }

        JOptionPane.showMessageDialog(this, "Bem-vindo, " + usuarioLogado.getNome());

        // Direciona para a tela conforme o tipo de usuário
        switch (usuarioLogado.getTipo()) {
            case "DOADOR":
                new MenuDoadorView(usuarioLogado).setVisible(true);
                break;

            case "RECEPTOR":
                new MenuReceptorView(usuarioLogado).setVisible(true);
                break;

            case "ADMIN":
                new MenuAdminView(usuarioLogado).setVisible(true);
                break;
        }

        this.dispose();
    }

    // MÉTODO MAIN — executa o projeto por aqui
    public static void main(String[] args) {
        new LoginView().setVisible(true);
    }
}
