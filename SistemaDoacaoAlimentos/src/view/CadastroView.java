/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author diego
 */

import data.BancoSimulado;
import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class CadastroView extends JFrame{
    private JTextField txtNome;
    private JTextField txtEmail;
    private JPasswordField txtSenha;
    private JComboBox<String> cbTipo;

    public CadastroView() {
        configurarTela();
    }

    private void configurarTela() {
        setTitle("Cadastro de Usuário");
        setSize(400, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(5, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        painel.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painel.add(txtNome);

        painel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        painel.add(txtEmail);

        painel.add(new JLabel("Senha:"));
        txtSenha = new JPasswordField();
        painel.add(txtSenha);

        painel.add(new JLabel("Tipo:"));
        cbTipo = new JComboBox<>(new String[]{"DOADOR", "RECEPTOR"});
        painel.add(cbTipo);

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnCancelar = new JButton("Cancelar");

        painel.add(btnCadastrar);
        painel.add(btnCancelar);

        btnCadastrar.addActionListener(e -> cadastrarUsuario());
        btnCancelar.addActionListener(e -> dispose());

        add(painel);
    }

    private void cadastrarUsuario() {
        String nome = txtNome.getText();
        String email = txtEmail.getText();
        String senha = new String(txtSenha.getPassword());
        String tipo = (String) cbTipo.getSelectedItem();

        if (nome.isBlank() || email.isBlank() || senha.isBlank()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return;
        }

        Usuario novo = new Usuario(nome, email, senha, tipo);

        BancoSimulado.usuarios.add(novo);

        JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");

        this.dispose();
    }
}
